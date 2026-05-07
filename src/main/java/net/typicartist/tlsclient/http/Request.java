package net.typicartist.tlsclient.http;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.typicartist.tlsclient.http.body.RequestBody;

/**
 * An HTTP request.
 */
public final class Request {
    private final String url;
    private final String method;
    private final Headers headers;
    private final List<String> headerOrder;
    private final RequestBody body;
    private final List<Cookie> cookies;
    private final Object tag;

    private Request(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers.build();
        this.headerOrder = Collections.unmodifiableList(new ArrayList<>(builder.headerOrder));
        this.body = builder.body;
        this.cookies = Collections.unmodifiableList(new ArrayList<>(builder.cookies));
        this.tag = builder.tag;
    }

    public String url() {
        return url;
    }

    public String method() {
        return method;
    }

    public Headers headers() {
        return headers;
    }

    public List<String> headerOrder() {
        return headerOrder;
    }

    public RequestBody body() {
        return body;
    }

    public List<Cookie> cookies() {
        return cookies;
    }

    public Object tag() {
        return tag;
    }

    @Override
    public String toString() {
        return "Request{method=}" + method + ", url=" + url + "}";
    }

    public static final class Builder {
        String url;
        String method = "GET";
        Headers.Builder headers = new Headers.Builder();
        List<String> headerOrder = new ArrayList<>();
        RequestBody body;
        List<Cookie> cookies = new ArrayList<>();
        Object tag;

        public Builder() {}

        Builder(Request request) {
            this.url = request.url;
            this.method = request.method;
            this.headers = request.headers.newBuilder();
            this.headerOrder = new ArrayList<>(request.headerOrder);
            this.body = request.body;
            this.cookies = new ArrayList<>(request.cookies);
            this.tag = request.tag;
        }

        public Builder url(String url) {
            if (url == null || url.isEmpty())
                throw new IllegalArgumentException("url is empty");
            this.url = url;
            return this;
        }

        public Builder header(String name, String value) {
            headers.set(name, value);
            return this;
        }

        public Builder addHeader(String name, String value) {
            headers.add(name, value);
            return this;
        }

        public Builder removeHeader(String name) {
            headers.remove(name);
            return this;
        }

        /**
         * Sets the header order for this request.
         * Useful for mimicking browser header order.
         */
        public Builder headerOrder(List<String> order) {
            this.headerOrder = new ArrayList<>(order);
            return this;
        }

        public Builder addCookie(Cookie cookie) {
            if (cookie == null)
                throw new IllegalArgumentException("cookie == null");
            this.cookies.add(cookie);
            return this;
        }

        public Builder cookies(List<Cookie> cookies) {
            if (cookies == null)
                throw new IllegalArgumentException("cookies == null");
            this.cookies = new ArrayList<>(cookies);
            return this;
        }

        public Builder tag(Object tag) {
            this.tag = tag;
            return this;
        }

        public Builder get() {
            return method("GET", null);
        }

        public Builder post(RequestBody body) {
            return method("POST", body);
        }

        public Builder put(RequestBody body) {
            return method("PUT", body);
        }

        public Builder patch(RequestBody body) {
            return method("PATCH", body);
        }

        public Builder delete() {
            return method("DELETE", null);
        }

        public Builder delete(RequestBody body) {
            return method("DELETE", body);
        }

        public Builder method(String method, RequestBody body) {
            if (method == url || method.isEmpty())
                throw new IllegalArgumentException("method is empty");
            this.method = method;
            this.body = body;
            return this;
        }

        public Request build() {
            if (url == null || url.isEmpty())
                throw new IllegalStateException("url is reuired");
            return new Request(this);
        }
    }
}
