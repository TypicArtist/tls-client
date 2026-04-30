package net.typicartist.tlsclient.internal.payload;

import java.util.List;
import java.util.Map;

/**
 * The payload returned from the tls-client DLL.
 */
public final class TLSResponsePayload {
    private String id;
    private int status;
    private String body;
    private String target;
    private String sessionId;
    private String usedProtocol;
    private Map<String, List<String>> headers;
    private Map<String, String> cookies;

    public TLSResponsePayload() {}

    public String getId() {
        return id;
    }

    public int getStatus() {
        return status;
    }

    public String getBody() {
        return body;
    }

    public String getTarget() {
        return target;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getUsedProtocol() {
        return usedProtocol;
    }

    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    public Map<String, String> getCookies() {
        return cookies;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setUsedProtocol(String usedProtocol) {
        this.usedProtocol = usedProtocol;
    }

    public void setHeaders(Map<String, List<String>> headers) {
        this.headers = headers;
    }

    public void setCookies(Map<String, String> cookies) {
        this.cookies = cookies;
    }
}
