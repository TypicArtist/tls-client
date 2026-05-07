package net.typicartist.tlsclient.internal.json;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import net.typicartist.tlsclient.http.Cookie;
import net.typicartist.tlsclient.internal.payload.TLSRequestPayload;
import net.typicartist.tlsclient.internal.payload.TLSResponsePayload;
import net.typicartist.tlsclient.tls.CustomTLSClient;

public final class JsonMapper {
    private JsonMapper() {}

    // -- Request ----------------------------------------------------

    public static byte[] toRequestBytes(TLSRequestPayload p) {
        return toRequestJson(p).getBytes(StandardCharsets.UTF_8);
    }

    public static String toRequestJson(TLSRequestPayload p) {
        JSONObject obj = new JSONObject();

        obj.put("requestId", p.getRequestId());
        obj.put("requestUrl", p.getRequestUrl());
        obj.put("requestMethod", p.getRequestMethod());
        obj.put("followRedirects", p.isFollowRedirects());
        obj.put("insecureSkipVerify", p.isInsecureSkipVerify());
        obj.put("withRandomTlsExtensionOrder", p.isWithRandomTlsExtensionOrder());
        obj.put("forceHttp1", p.isForceHttp1());
        obj.put("isByteRequest", p.isByteRequest());
        obj.put("isByteResponse", p.isByteResponse());
        obj.put("withoutCookieJar", p.isWithoutCookieJar());
        obj.put("withDebug", p.isWithDebug());
        obj.put("catchPanics", p.isCatchPanics());
        obj.put("isRotatingProxy", p.isRotatingProxy());
        obj.put("timeoutSeconds", p.getTimeoutSeconds());
        obj.put("timeoutMilliseconds", p.getTimeoutMilliseconds());

        if (p.getTlsClientIdentifier() != null) {
            obj.put("tlsClientIdentifier", p.getTlsClientIdentifier());
        }

        if (p.getCustomTLSClient() != null) {
            obj.put("customTlsClient", toCustomTlsClient(p.getCustomTLSClient()));
        }

        if (p.getSessionId() != null) {
            obj.put("sessionId", p.getSessionId());
        }

        if (p.getProxyUrl() != null) {
            obj.put("proxyUrl", p.getProxyUrl());
        }

        if (p.getRequestBody() != null) {
            obj.put("requestBody", p.getRequestBody());
        }

        // headers: {"key", "value", ...}
        JSONObject headers = new JSONObject();
        if (p.getRequestHeaders() != null) {
            p.getRequestHeaders().forEach(headers::put);
        }
        obj.put("headers", headers);

        // headerOrder: ["key1", "key2", ...]
        if (p.getHeaderOrder() != null && !p.getHeaderOrder().isEmpty()) {
            obj.put("headerOrder", new JSONArray(p.getHeaderOrder()));
        }

        // requestCookies: [{"name": "value"}, ...]
        if (p.getRequestCookies() != null && !p.getRequestCookies().isEmpty()) {
            JSONArray cookies = new JSONArray();
            for (Map<String, String> cookie : p.getRequestCookies()) {
                JSONObject c = new JSONObject();
                cookie.forEach(c::put);
                cookies.put(c);
            }
            obj.put("requestCookies", cookies);
        }

        // certificatePinningHosts: {"host": "sha256hash", ...}
        if (p.getCertificatePinningHosts() != null &&!p.getCertificatePinningHosts().isEmpty()) {
            JSONObject pins = new JSONObject();
            p.getCertificatePinningHosts().forEach(pins::put);
            obj.put("certificatePinningHosts", pins);
        }

        return obj.toString();
    }

    private static JSONObject toCustomTlsClient(CustomTLSClient c) {
        JSONObject obj = new JSONObject();
        obj.put("ja3String", c.ja3String());
        obj.put("connectionFlow", c.connectionFlow());

        if (c.h2Settings() != null) {
            JSONObject h2 = new JSONObject();
            h2.put("HEADER_TABLE_SIZE", c.h2Settings().headerTableSize());
            h2.put("MAX_CONCURRENT_STREAMS", c.h2Settings().maxConcurrentStreams());
            h2.put("INITIAL_WINDOW_SIZE", c.h2Settings().initialWindowSize());
            h2.put("MAX_HEADER_LIST_SIZE", c.h2Settings().maxHeaderListSize());
            obj.put("h2Settings", h2);
        }

        putStringArray(obj, "h2SettingsOrder", c.h2SettingsOrder());
        putStringArray(obj, "supportedSignatureAlgorithms", c.supportedSignatureAlgorithms());
        putStringArray(obj, "supportedVersions", c.supportedVersions());
        putStringArray(obj, "keyShareCurves", c.keyShareCurves());
        putStringArray(obj, "certCompressionAlgos", c.certCompressionAlgos());
        putStringArray(obj, "pseudoHeaderOrder", c.pseudoHeaderOrder());
        putStringArray(obj, "priorityFrames", c.priorityFrames());

        return obj; 
    }

    public static TLSResponsePayload fromResponseJson(String json) {
        JSONObject obj = new JSONObject(json);

        TLSResponsePayload resp = new TLSResponsePayload();
        resp.setId(obj.optString("id", ""));
        resp.setStatus(obj.optInt("status", 0));
        resp.setBody(obj.optString("body", ""));
        resp.setTarget(obj.optString("target", ""));
        resp.setSessionId(obj.optString("sessionId", null));
        resp.setUsedProtocol(obj.optString("usedProtocol", null));

        // headers: {"Content-Type": ["application/json"], ...}
        Map<String, List<String>> headers = new LinkedHashMap<>();
        if (obj.has("headers") && !obj.isNull("headers")) {
            JSONObject rawHeaders = obj.getJSONObject("headers");
            for (String key : rawHeaders.keySet()) {
                JSONArray vals = rawHeaders.getJSONArray(key);
                List<String> list = new ArrayList<>();
                for (int i = 0; i < vals.length(); i++) {
                    list.add(vals.getString(i));
                }
                headers.put(key, list);
            }
        }
        resp.setHeaders(headers);

        // cookies: {"name": "value", ...}
        Map<String, String> cookies = new LinkedHashMap<>();
        if (obj.has("cookies") && !obj.isNull("cookies")) {
            JSONObject rawCookies = obj.getJSONObject("cookies");
            for (String key : rawCookies.keySet()) {
                cookies.put(key, rawCookies.optString(key, ""));
            }
        }
        resp.setCookies(cookies);

        return resp;
    }

    // -- Session operations -----------------------------------------

    public static byte[] toDestroySessionBytes(String sessionId) {
        return new JSONObject()
            .put("sessionId", sessionId)
            .toString()
            .getBytes(StandardCharsets.UTF_8);
    }

    public static byte[] toGetCookiesBytes(String sessionId, String url) {
        return new JSONObject()
            .put("sessionId", sessionId)
            .put("url", url)
            .toString()
            .getBytes(StandardCharsets.UTF_8);
    }

    public static List<Cookie> fromCookiesJson(String json) {
        JSONObject obj = new JSONObject(json);
        List<Cookie> result = new ArrayList<>();

        if (!obj.has("cookies")) return result;

        JSONArray arr = obj.getJSONArray("cookies");
        for (int i = 0; i < arr.length(); i++) {
            JSONObject c = arr.getJSONObject(i);
            result.add(new Cookie.Builder()
                .name(c.optString("name", ""))
                .value(c.optString("value", ""))
                .path(c.optString("path", null))
                .domain(c.optString("domain", null))
                .expires(c.optString("expires", null))
                .rawExpires(c.optString("rawExpires", null))
                .maxAge(c.optInt("maxAge", 0))
                .secure(c.optBoolean("secure", false))
                .httpOnly(c.optBoolean("httpOnly", false))
                .sameSite(c.optInt("sameSite", 0))
                .raw(c.optString("raw", null))
                .unparsed(c.optString("unparsed", null))
                .build()
            );
        }
        return result;
    }

    // -- Helpers ----------------------------------------------------

    private static void putStringArray(JSONObject obj, String key, List<String> list) {
        if (list != null && !list.isEmpty()) {
            obj.put(key, new JSONArray(list));
        }
    }
}
