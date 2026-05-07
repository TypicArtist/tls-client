package net.typicartist.tlsclient.http;

import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import net.typicartist.tlsclient.http.body.ResponseBody;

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

    public Request request() {
        return request;
    }

    public int code() {
        return code;
    }

    public Headers headers() {
        return headers;
    }

    public ResponseBody body() {
        return body;
    }

    public String sessionId() {
        return sessionId;
    }

    public String target() {
        return target;
    }

    public String usedProtocol() {
        return usedProtocol;
    }

    public Map<String, String> cookies() {
        return cookies;
    }

    public boolean isSuccessful() {
        return code >= 200 && code <= 300;
    }

    public String header(String name) {
        return headers.get(name);
    }

    /**
     * Parses the response body as a JSONObject.
     * @throws org.json.JSONException if the body is not a valid JSON object
     */
    public JSONObject json() {
        if (body == null) throw new IllegalStateException("body is null");
        return new JSONObject(body.string());
    }

    /**
     * Parses the response body as a JSONArray.
     * @throws org.json.JSONException if the body is not a valid JSON array
     */
    public JSONArray jsonArray() {
        if (body == null) throw new IllegalStateException("body is null");
        return new JSONArray(body.string());
    }

    @Override
    public String toString() {
        return "Response{code=" + code + ", url=" + (request != null ? request.url() : "null") + "}";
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

        public Builder request(Request request) {
            this.request = request;
            return this;
        }

        public Builder code(int code) {
            this.code = code;
            return this;
        }

        public Builder headers(Headers headers) {
            this.headers = headers;
            return this;
        }

        public Builder body(ResponseBody body) {
            this.body = body;
            return this;
        }

        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder target(String target) {
            this.target = target;
            return this;
        }

        public Builder usedProtocol(String usedProtocol) {
            this.usedProtocol = usedProtocol;
            return this;
        }

        public Builder cookies(Map<String, String> cookies) {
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
