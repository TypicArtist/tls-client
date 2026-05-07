package net.typicartist.tlsclient.internal;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

/**
 * JNA bindings for the tls-client native library.
 */
public interface TLSClientLib extends Library {
    String VERSION = "1.14.0";

    TLSClientLib INSTANCE = (TLSClientLib) Native.loadLibrary(
        NativeLoader.getLibraryName(),  
        TLSClientLib.class
    );

    /**
     * Executes an HTTP request.
     * 
     * @param requestPayload UTF-8 encoded JSON payload
     * @param sessionId session ID (must match the one in the payload)
     * @return pointer to the JSON response string
     */
    Pointer request(String requestPayload, String sessionId);

    /**
     * Frees the memory allocated for a response.
     * 
     * @param id the response ID returned in the response JSON
     */
    void freeMemory(String id);

    /**
     * Fetches cookies stored in the session for the given URL.
     * 
     * @param payload JSON payload with sessionId and url
     * @return pointer to the JSON response string
     */
    Pointer getCookiesFromSession(byte[] payload);

    /**
     * Destroys a session and releases associated resources.
     * 
     * @param payload JSON payload with sessionId
     * @return pointer to the JSON response string
     */
    Pointer destroySession(byte[] payload);

    /**
     * Destroys all sessions.
     * 
     * @return pointer to the JSON response string
     */
    Pointer destoryAll();
}
