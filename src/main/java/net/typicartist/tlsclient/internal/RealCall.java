package net.typicartist.tlsclient.internal;

import java.util.concurrent.atomic.AtomicBoolean;

import net.typicartist.tlsclient.Call;
import net.typicartist.tlsclient.Callback;
import net.typicartist.tlsclient.Request;
import net.typicartist.tlsclient.TLSClient;

/**
 * Concrete implementation of Call.
 */
public final class RealCall implements Call {
    private final TLSClient client;
    private final Request request;
    private final String sessionId;
    private final AtomicBoolean executed = new AtomicBoolean(false);

    public RealCall(TLSClient client, Request request, String sessionId) {
        this.client = client;
        this.request = request;
        this.sessionId = sessionId;
    }

    @Override
    public Request request() {
        if (!executed.compareAndSet(false, true))
            throw new IllegalStateException("Already executed");
        return getResponseWithInterceptors();
    }

    @Override
    public void enqueue(Callback callback) {
        if (!executed.compareAndSet(false, true))
            throw new IllegalStateException("Already executed");
    }
}
