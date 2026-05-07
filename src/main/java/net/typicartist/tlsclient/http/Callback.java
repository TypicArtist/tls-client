package net.typicartist.tlsclient.http;

import java.io.IOException;

/**
 * Callback for asynchronous HTTP calls.
 */
public interface Callback {
    /**
     * Called when the request could not be executed due to cancellation.
     */
    void onFailure(Call call, IOException e);

    /**
     * Called when the HTTP response was successfully returned by the remote server.
     */
    void onResponse(Call call, Response response) throws IOException;
}
