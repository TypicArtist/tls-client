package net.typicartist.tlsclient.internal;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

public interface TLSClientLib extends Library {
    TLSClientLib INSTANCE = (TLSClientLib) Native.loadLibrary(
        NativeLoader.getLibraryName(),  
        TLSClientLib.class
    );

    Pointer request(byte[] requestPayload, String sessionId);

    void freeMemory(String id);

    Pointer getCookiesFromSession(byte[] payload);

    Pointer destroySession(byte[] payload);

    Pointer destoryAll();
}
