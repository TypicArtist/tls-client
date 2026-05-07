package net.typicartist.tlsclient.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import net.typicartist.tlsclient.Interceptor;
import net.typicartist.tlsclient.TLSClient;
import net.typicartist.tlsclient.http.Call;
import net.typicartist.tlsclient.http.Callback;
import net.typicartist.tlsclient.http.Request;
import net.typicartist.tlsclient.http.Response;

/**
 * Concrete implementation of Call.
 */
public final class RealCall implements Call {
    private final TLSClient client;
    private final Request originalRequest; 
    private final String sessionId;
    private final AtomicBoolean executed = new AtomicBoolean(false);

    public RealCall(TLSClient client, Request request, String sessionId) {
        this.client = client;
        this.originalRequest = request;
        this.sessionId = sessionId;
    }

    @Override
    public Request request() {
        return originalRequest;
    }

    @Override
    public Response execute() throws IOException {
        if (!executed.compareAndSet(false, true))
            throw new IllegalStateException("Already executed");
        return getResponseWithInterceptors();
    }

    @Override
    public void enqueue(Callback callback) {
        if (!executed.compareAndExchange(false, true))
            throw new IllegalStateException("Already executed");
        client.dispatcher().submit(() -> {
            try {
                callback.onResponse(this, getResponseWithInterceptors());
            } catch (IOException e) {
                callback.onFailure(this, e);
            }
        });
    }

    @Override
    public boolean isExecuted() {
        return executed.get();
    }

    @Override
    public Call clone() {
        return new RealCall(client, originalRequest, sessionId);
    }

    private Response getResponseWithInterceptors() throws IOException {
        List<Interceptor> interceptors = new ArrayList<>(client.interceptors());
        interceptors.add(new TLSClientInterceptor(client, sessionId));

        Interceptor.Chain chain = new RealInterceptorChain(interceptors, 0, originalRequest);
        return chain.proceed(originalRequest);
    }
}
