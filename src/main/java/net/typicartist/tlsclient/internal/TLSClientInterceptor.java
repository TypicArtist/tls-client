package net.typicartist.tlsclient.internal;

import com.sun.jna.Pointer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.typicartist.tlsclient.Interceptor;
import net.typicartist.tlsclient.TLSClient;
import net.typicartist.tlsclient.http.Cookie;
import net.typicartist.tlsclient.http.Headers;
import net.typicartist.tlsclient.http.MediaType;
import net.typicartist.tlsclient.http.Request;
import net.typicartist.tlsclient.http.Response;
import net.typicartist.tlsclient.http.body.ResponseBody;
import net.typicartist.tlsclient.internal.json.JsonMapper;
import net.typicartist.tlsclient.internal.payload.TLSRequestPayload;
import net.typicartist.tlsclient.internal.payload.TLSResponsePayload;

/**
 * The terminal interceptor that actually calls the tls-client native library.
 */
public final class TLSClientInterceptor implements Interceptor {
    private final TLSClient client;
    private final String sessionId;

    public TLSClientInterceptor(TLSClient client, String sessionId) {
        this.client = client;
        this.sessionId = sessionId;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        
        

        TLSRequestPayload payload = buildPayload(request);
        String payloadBytes = JsonMapper.toRequestJson(payload);

        Pointer ptr = TLSClientLib.INSTANCE.request(payloadBytes, payload.getSessionId() != null ? payload.getSessionId() : "");
        if (ptr == null)
            throw new IOException("tls-client returned null pointer");

        String rawJson = ptr.getString(0);
        TLSResponsePayload tlsResp = JsonMapper.fromResponseJson(rawJson);

        try {
             TLSClientLib.INSTANCE.freeMemory(tlsResp.getId());
        } catch (Exception ignored) {}

        if (tlsResp.getStatus() == 0)
            throw new IOException("tls-client error: " + tlsResp.getBody());

        return toResponse(request, tlsResp);
    }

    private TLSRequestPayload buildPayload(Request request) {
        TLSRequestPayload.Builder builder = new TLSRequestPayload.Builder()
            .requestId(UUID.randomUUID().toString())
            .requestUrl(request.url())
            .requestMethod(request.method())
            .followRedirects(client.followRedirects())
            .insecureSkipVerify(client.insecureSkipVerify())
            .withRandomTlsExtensionOrder(client.withRandomTlsExtensionOrder())
            .forceHttp1(client.forceHttp1())
            .withoutCookieJar(client.withoutCookieJar())
            .withDebug(client.withDebug())
            .catchPanics(client.catchPanics())
            .timeoutSeconds(client.timeoutSeconds())
            .timeoutMilliseconds(client.timeoutMilliseconds())
            .headerOrder(request.headerOrder().isEmpty() 
                ? new ArrayList<>(request.headers().names()) 
                : request.headerOrder());
        
        if (sessionId != null) {
            builder.sessionId(sessionId);
        }

        if (client.proxyUrl() != null) {
            builder.proxyUrl(client.proxyUrl());
        }

        if (client.customTLSClient() != null) {
            builder.customTLSClient(client.customTLSClient());
        } else {
            builder.tlsClientIdentifier(client.tlsIdentifier().value());
        }

        if (client.certificatePinningHosts() != null) {
            builder.certificatePinningHosts(client.certificatePinningHosts());
        }

        if (request.body() != null) {
            builder.requestBody(request.body().string());
            builder.isByteRequest(request.body().isByte());
        }

        Map<String, String> headers = new LinkedHashMap<>(request.headers().toMap());
        if (request.body() != null && request.body().contentType() != null) {
            headers.putIfAbsent("Content-Type", request.body().contentType().toString());
        }
        builder.requestHeaders(headers);

        if (!request.cookies().isEmpty()) {
            List<Map<String, String>> cookieList = new ArrayList<>();
            for (Cookie c: request.cookies()) {
                Map<String, String> map = new LinkedHashMap<>();
                map.put(c.name(), c.value());
                cookieList.add(map);
            }
            builder.requestCookies(cookieList);
        }

        return builder.build();
    }

    private Response toResponse(Request request, TLSResponsePayload p) {
        // headers: Map<String, List<String>> → Headers
        Headers.Builder headerBuilder = new Headers.Builder();
        if (p.getHeaders() != null) {
            for (Map.Entry<String, List<String>> entry : p.getHeaders().entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    headerBuilder.set(entry.getKey(), entry.getValue().get(0));
                }
            }
        }

        // Content-Type → MediaType
        String contentTypeStr = headerBuilder.get("Content-Type");
        MediaType contentType = contentTypeStr != null ? MediaType.parse(contentTypeStr) : null;

        return new Response.Builder()
            .request(request)
            .code(p.getStatus())
            .headers(headerBuilder.build())
            .body(ResponseBody.create(contentType, p.getBody() != null ? p.getBody() : ""))
            .sessionId(p.getSessionId())
            .target(p.getTarget())
            .usedProtocol(p.getUsedProtocol())
            .cookies(p.getCookies())
            .build();
    }
}
 