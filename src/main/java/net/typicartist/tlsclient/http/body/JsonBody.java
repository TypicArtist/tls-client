package net.typicartist.tlsclient.http.body;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import net.typicartist.tlsclient.http.MediaType;

/**
 * A JSON request body.
 * 
 * <pre>{@code
 * RequestBody body = new JsonBody.Builder()
 *      .put("username", "test")
 *      .put("password", "pass")
 *      .build()
 * 
 * // or directly get the body from string
 * RequestBody body = JsonBody.of("{\"username\":\"test\"}");
 * }</pre>
 */
public final class JsonBody extends RequestBody {
    private final String json;

    private JsonBody(String json) {
        super(null, json);
        this.json = json;
    }

    /**
     * Creates a JsonBody from a raw JSON string.
     */
    public static JsonBody of(String json) {
        if (json == null)
            throw new IllegalArgumentException("json == null");
        return new JsonBody(json);
    }

    @Override
    public MediaType contentType() {
        return MediaType.parse("application/json; charset=UTF-8");
    }

    @Override
    public String string() {
        return json;
    }

    @Override
    public byte[] bytes() {
        return json.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public long contentLength() {
        return bytes().length;
    }

    @Override
    public boolean isByte() {
        return false;
    }

    public static final class Builder {
        private final JSONObject obj = new JSONObject();

        public Builder put(String key, String value) {
            obj.put(key, value);
            return this;
        }

        public Builder put(String key, int value) {
            obj.put(key, value);
            return this;
        }

        public Builder put(String key, long value) {
            obj.put(key, value);
            return this;
        }

        public Builder put(String key, double value) {
            obj.put(key, value);
            return this;
        }

        public Builder put(String key, boolean value) {
            obj.put(key, value);
            return this;
        }

        public Builder put(String key) {
            obj.put(key, JSONObject.NULL);
            return this;
        }

        /**
         * Puts a nested object.
         */
        public Builder put(String key, Map<String, ?> map) {
            JSONObject nested = new JSONObject();
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                nested.put(entry.getKey(), entry.getValue());
            }
            obj.put(key, nested);
            return this;
        }

        /**
         * Puts an  array of strings.
         */
        public Builder put(String key, List<?> list) {
            obj.put(key, new JSONArray(list));
            return this;
        }

        public JsonBody build() {
            return new JsonBody(obj.toString());
        }
    }
}
