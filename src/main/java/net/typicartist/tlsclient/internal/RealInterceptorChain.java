package net.typicartist.tlsclient.internal;

import java.io.IOException;
import java.util.List;

import net.typicartist.tlsclient.Interceptor;
import net.typicartist.tlsclient.http.Request;
import net.typicartist.tlsclient.http.Response;

/**
 * A concrete interceptor chain that carries the entire interceptor list. 
 */
public final class RealInterceptorChain implements Interceptor.Chain {
    private final List<Interceptor> interceptors;
    private final int index;
    private final Request request;
 
    public RealInterceptorChain(List<Interceptor> interceptors, int index, Request request) {
        this.interceptors = interceptors;
        this.index = index;
        this.request = request;
    }

    @Override
    public Request request() {
        return request;
    }

    @Override
    public Response proceed(Request request) throws IOException {
        if (index >= interceptors.size()) {
            throw new IllegalStateException("No more interceptors");
        }
        RealInterceptorChain next = new RealInterceptorChain(interceptors, index + 1, request);
        Interceptor interceptor = interceptors.get(index);
        return interceptor.intercept(next);
    }
}
