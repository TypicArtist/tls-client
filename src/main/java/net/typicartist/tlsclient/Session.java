package net.typicartist.tlsclient;

import java.io.IOException;
import java.util.List;

import net.typicartist.tlsclient.http.Call;
import net.typicartist.tlsclient.http.Cookie;
import net.typicartist.tlsclient.http.Request;

/**
 * A session that persists cookies across requests.
 */
public final class Session {
    private final TLSClient client;
    private final String sessionId;

    Session(TLSClient client, String sessionId) {
        this.client = client;
        this.sessionId = sessionId;
    }

    public String sessionId() {
        return sessionId;
    }

    /**
     * Creates a new Call bound to this session.
     */
    public Call newCall(Request request) {
        return client.newSessionCall(request, sessionId);
    }

    /**
     * Fetches all cookies stored in this session for the given URL.
     */
    public List<Cookie> getCookies(String url) throws IOException {
        return client.getCookiesFromSession(sessionId, url);
    }

    /**
     * Destroys this session and releases associated resources.
     */
    public boolean destroy() throws IOException {
        return client.destroySession(sessionId);
    }
}
