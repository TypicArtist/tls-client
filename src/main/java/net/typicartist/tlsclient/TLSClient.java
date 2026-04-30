package net.typicartist.tlsclient;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

import net.typicartist.tlsclient.internal.NativeLoader;

/**
 * The main TLS-aware HTTP client.
 * 
 * <pre>{@code
 * TLSClient client = TLSClient.newBuilder()
 *      .tlsIdentifier(TLSIdentifier.CHROME_124)
 *      .build();
 * 
 * Request request = new Request.Builder()
 *      .url("https://example.com")
 *      .get()
 *      .build();
 * 
 * Response response = client.newCall(request).execute();
 * }</pre>
 */
public final class TLSClient {
    private final TLSIdentifier tlsIdentifier;
    private final CustomTLSClient customTlsClient;
    private final int timeoutSeconds;
    private final int timeoutMilliseconds;
    private final boolean followRedirects;
    private final boolean insecureSkipVerify;
    private final boolean withRandomTlsExtensionOrder;
    private final boolean forceHttp1;
    private final boolean withoutCookieJar;
    private final boolean withDebug;
    private final boolean catchPanics;
    private final String proxyUrl;
    private final boolean isRotationProxy;
    private final Map<String, String> certificatePinningHosts;
    private final List<Interceptor> interceptors;
    private final ExecutorService disptcher;

    static {
        NativeLoader.getLibraryName();
    }

    
}
