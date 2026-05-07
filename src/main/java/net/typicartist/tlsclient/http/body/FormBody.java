package net.typicartist.tlsclient.http.body;

import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import net.typicartist.tlsclient.http.MediaType;

/**
 * A form-encoded request body/
 * 
 * <pre>{@code
 * FromBody body = new FormBody.Builder()
 *      .add("username", "test")
 *      .add("password", "pass")
 *      .build();
 * Request request = new Request.Builder()
 *      .url("https://example.com/login")
 *      .post(body)
 *      .build();
 * }</pre>
 */
public final class FormBody extends RequestBody {
    private final List<String> names;
    private final List<String> values;
    private final Charset charset;

    private FormBody(List<String> names, List<String> values, Charset charset) {
        super(null, (String) null);
        this.names = names;
        this.values = values;
        this.charset = charset;
    }

    @Override
    public MediaType contentType() {
        return MediaType.parse("application/x-www-form-urlencoded; charset=" + charset.name());
    }

    @Override
    public String string() {
        return buildEncodedString();
    }

    @Override
    public byte[] bytes() {
        return buildEncodedString().getBytes(charset);
    }

    @Override
    public long contentLength() {
        return bytes().length;
    }

    @Override
    public boolean isByte() {
        return false;
    }

    public int size() {
        return names.size();
    }

    public String name(int index) {
        return names.get(index);
    }

    public String value(int index) {
        return values.get(index);
    }

    private String buildEncodedString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) sb.append("&");
            sb.append(encode(names.get(i)));
            sb.append("=");
            sb.append(encode(values.get(i)));
        }
        return sb.toString();
    }

    private String encode(String value) {
        try {
            return URLEncoder.encode(value, charset.name());
        } catch (Exception e) {
            throw new RuntimeException("Failed to encode: " + value, e);
        }
    }

    public static final class Builder {
        private final List<String> names = new ArrayList<>();
        private final List<String> values = new ArrayList<>();
        private Charset charset = StandardCharsets.UTF_8;

        /**
         * Sets the charset for URL encoding. Defaults to UTF-8
         */
        public Builder charset(Charset charset) {
            if (charset == null) throw new IllegalArgumentException("charset == null");
            this.charset = charset;
            return this;
        }

        /**
         * Adds a form filed with the given name and value.
         */
        public Builder add(String name, String value) {
            if (name == null) throw new IllegalArgumentException("name == null");
            if (value == null) throw new IllegalArgumentException("value == null");
            names.add(name);
            values.add(value);
            return this;
        }

        public FormBody build() {
            return new FormBody(
                new ArrayList<>(names),
                new ArrayList<>(values),
                charset
            );
        }
    }
}
