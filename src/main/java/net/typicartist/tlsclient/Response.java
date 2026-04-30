package net.typicartist.tlsclient;

import java.util.Map;

/**
 * An HTTP response.
 */
public class Response {
    private final Request request;
    private final int code;
    private final Headers headers;
    private final ResponseBody body;
    private final String sessionId;
    private final String target;
    private final String usedProtocol;
    private final Map<String, String> cookies;

    private Response(Builder builder) {
        this.request = builder.request;
        this.code = builder.code;
        this.headers = builder.headers != null ? builder.headers : new Headers.Builder().build();
        this.body = builder.body;
        this.sessionId = builder.sessionId;
        this.target = builder.target;
        this.usedProtocol = builder.usedProtocol;
        this.cookies = builder.cookies;
    }

    public Request getRequest() {
        return request;
    }

    public int getCode() {
        return code;
    }

    public Headers getHeaders() {
        return headers;
    }

    public ResponseBody getBody() {
        return body;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getTarget() {
        return target;
    }

    public String getUsedProtocol() {
        return usedProtocol;
    }

    public Map<String, String> getCookies() {
        return cookies;
    }

    public boolean isSuccessful() {
        return code >= 200 && code <= 300;
    }

    public String header(String name) {
        return headers.get(name);
    }

    @Override
    public String toString() {
        return "Response{code=" + code + ", url=" + (request != null ? request.getUrl() : "null") + "}";
    }

    public static final class Builder {
        Request request;
        int code = -1;
        Headers headers;
        ResponseBody body;
        String sessionId;
        String target;
        String usedProtocol;
        Map<String, String> cookies;

        public Builder setRequest(Request request) {
            this.request = request;
            return this;
        }

        public Builder setCode(int code) {
            this.code = code;
            return this;
        }

        public Builder setHeaders(Headers headers) {
            this.headers = headers;
            return this;
        }

        public Builder setBody(ResponseBody body) {
            this.body = body;
            return this;
        }

        public Builder setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder setTarget(String target) {
            this.target = target;
            return this;
        }

        public Builder setUsedProtocol(String usedProtocol) {
            this.usedProtocol = usedProtocol;
            return this;
        }

        public Builder setCookies(Map<String, String> cookies) {
            this.cookies = cookies;
            return this;
        }

        public Response build() {
            if (code < 0)
                throw new IllegalStateException("code is required");
            return new Response(this);
        }
    }
}
