package net.typicartist.tlsclient.internal.json;

import org.json.JSONObject;

import net.typicartist.tlsclient.internal.payload.TLSRequestPayload;

public final class JsonMapper {
    private JsonMapper() {}

    // -- Request ----------------------------------------------------
    public static byte[] toRequestBytes(TLSRequestPayload p) {
        
    }

    public static String toRequestJson(TLSRequestPayload p) {
        JSONObject obj = new JSONObject();

        obj.put("requestId", p.getRequestId());
        obj.put("requestUrl", p.getRequestUrl());
        obj.put("requestMethod", p.getRequestMethod());
    }
}
