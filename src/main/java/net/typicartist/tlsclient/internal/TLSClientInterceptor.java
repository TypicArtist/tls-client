package net.typicartist.tlsclient.internal;

import java.io.IOException;

import net.typicartist.tlsclient.Interceptor;
import net.typicartist.tlsclient.Request;
import net.typicartist.tlsclient.Response;
import net.typicartist.tlsclient.TLSClient;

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

        
    }
}
 