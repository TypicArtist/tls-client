package net.typicartist.tlsclient.http.body;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import net.typicartist.tlsclient.http.MediaType;

/**
 * The body of an HTTP request.
 */
public class RequestBody {
    private final MediaType contentType;
    private final String stringContent;
    private final byte[] byteContent;
    private final boolean isByte;

    protected RequestBody(MediaType contentType, String content) {
        this.contentType = contentType;
        this.stringContent = content;
        this.byteContent = null;
        this.isByte = false;
    }

    protected RequestBody(MediaType contentType, byte[] content) {
        this.contentType = contentType;
        this.stringContent = null;
        this.byteContent = content;
        this.isByte = true;
    }

    /**
     * Creates a RequestBody from a String.
     */
    public static RequestBody create(String content, MediaType contentType) {
        if (content == null)
            throw new IllegalArgumentException("content == null");
        return new RequestBody(contentType, content);
    }

    /**
     * Creates a RequestBody from a byte array.
     */
    public static RequestBody create(byte[] content, MediaType contentType) {
        if (content == null)
            throw new IllegalArgumentException("content == null");
        return new RequestBody(contentType, content);
    }

    /**
     * Returns the Content-Type of this body, or null if none.
     */
    public MediaType contentType() {
        return contentType;
    }

    /**
     * Returns treu if this body holds binary content.
     */
    public boolean isByte() {
        return isByte;
    }

    /**
     * Returns the content as a String.
     * If the body is binary, converts using the charset in contentType,
     * falling back to UTF-8.
     */
    public String string() {
        if (!isByte) return stringContent;

        Charset charset = StandardCharsets.UTF_8;
        if (contentType != null && contentType.charset() != null) {
            charset = contentType.charset();
        }
        return new String(byteContent, charset);
    }

    /**
     * Returns the content as a byte array.
     * If the body is a String, encodes using the charset in contentType,
     * falling back to UTF-8.
     */
    public byte[] bytes() {
        if (isByte) return byteContent;

        Charset charset = StandardCharsets.UTF_8;
        if (contentType != null && contentType.charset() != null) {
            charset = contentType.charset();
        }
        return stringContent.getBytes(charset);
    }

    /**
     * Returns the conent length in bytes, or -1 if unknown.
     */
    public long contentLength() {
        if (isByte) return byteContent.length;
        return bytes().length;
    }
}
