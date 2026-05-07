package net.typicartist.tlsclient.http;

import java.io.IOException;

/**
 * A call is a request that has been prepared for execution.
 */
public interface Call {
    Request request();
    Response execute() throws IOException;
    void enqueue(Callback callback);
    boolean isExecuted();
    Call clone();
}
