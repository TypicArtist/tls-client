package net.typicartist.tlsclient;

/**
 * A session that persists cookies across requests.
 */
public final class Session {
    private Object client;
    private final String sessionId;

    Session(Object client, String sessionId) {
        this.client = client;
        this.sessionId = sessionId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void newCall(Request request) {
        
    }
}
