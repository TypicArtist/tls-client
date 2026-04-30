package net.typicartist.tlsclient;

import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;

/**
 * An RFC 2045 Media Type (also known as a MIME type).
 */
public final class MediaType {
    private final String type;
    private final String subtype;
    private final String charset;
    private final String mediaType;

    private MediaType(String type, String subtype, String charset, String mediaType) {
        this.type = type;
        this.subtype = subtype;
        this.charset = charset;
        this.mediaType = mediaType;
    }

    /**
     * Parses a media type string.
     * Returns null if the string is not a valid media type.
     * 
     * @param mediaType e.g. "application/json; charset=UTF-8"
     * @return MediaType or null
     */
    public static MediaType parse(String mediaType) {
        if (mediaType == null || mediaType.isEmpty()) return null;

        String[] parts = mediaType.split(";");
        if (parts.length == 0) return null;

        String typePart = parts[0].trim();
        String[] typeAndSubtype = typePart.split("/");
        if (typeAndSubtype.length != 2) return null;

        String type = typeAndSubtype[0].trim().toLowerCase();
        String subtype = typeAndSubtype[1].trim().toLowerCase();
        if (type.isEmpty() || subtype.isEmpty()) return null;

        String charset = null;
        for (int i = 1; i < parts.length; i++) {
            String param = parts[i].trim();
            if (param.toLowerCase().startsWith("charset=")) {
                charset = param.substring("charset=".length()).trim();
                if (charset.startsWith("\"") && charset.endsWith("\"")) {
                    charset = charset.substring(1, charset.length() - 1);
                }
                if (charset.isEmpty()) charset = null;
            }
        }
        return new MediaType(type, subtype, charset, mediaType.trim());
    }

    /**
     * Returns the high-level media type, such as "application", "image", or "text".
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the specific media subtype, such as "json", "plain", or "html".
     */
    public String getSubtype() {
        return subtype;
    }

    /**
     * Returns the charset specified in this media type, or null if none.
     */
    public Charset getCharset() {
        return getCharset(null);
    }

    /**
     * Returns the charset specified in this media type, or {@code defaultValue} if none.
     */
    public Charset getCharset(Charset defaultValue) {
        if (charset == null) return defaultValue;
        try {
            return Charset.forName(charset);
        } catch (IllegalCharsetNameException | UnsupportedCharsetException e) {
            return defaultValue;
        }
    }

    /**
     * Returns the charset name as a string, or null if none.
     */
    public String getCharsetName() {
        return charset;
    }

    @Override
    public String toString() {
        return mediaType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MediaType)) return false;
        return mediaType.equalsIgnoreCase(((MediaType) obj).mediaType);
    }

    @Override
    public int hashCode() {
        return mediaType.toLowerCase().hashCode();
    }
}
