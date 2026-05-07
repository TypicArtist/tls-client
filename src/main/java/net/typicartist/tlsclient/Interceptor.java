package net.typicartist.tlsclient;

import java.io.IOException;

import net.typicartist.tlsclient.http.Request;
import net.typicartist.tlsclient.http.Response;

/**
 * Observes, modifies, and potentially short-circuits requests going out and responses coming in.
 */
public interface Interceptor {
    Response intercept(Chain chain) throws IOException;

    interface Chain {
        Request request();
        Response proceed(Request request) throws IOException;
    }
}
