package net.typicartist.tlsclient.http;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * The header fields of a single HTTP message.
 */
public final class Headers {
    private final LinkedHashMap<String, String> map;

    private Headers(Builder builder) {
        this.map = new LinkedHashMap<>(builder.map);
    }

    /**
     * Returns the value for the header with the given name, or null if none.
     * Name is case-insensitive.
     */
    public String get(String name) {
        if (name == null) return null;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) {
                return entry.getValue();
            }
        }
        return null;
    }

    /**
     * Returns an unmodifiable set of header names.
     */
    public Set<String> names() {
        return Collections.unmodifiableSet(map.keySet());
    }

    /**
     * Returns an unmodifiable view of headers as a map
     */
    public Map<String, String> toMap() {
        return Collections.unmodifiableMap(map);
    }

    /**
     * Returns the number of headers.
     */
    public int size() {
        return map.size();
    }

    /**
     * Returns true if there are no headers.
     */
    public boolean isEmpty() {
        return map.isEmpty();
    }

    /**
     * Returns a new Builder with the same headers.
     */
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.map.putAll(map);
        return builder;
    }
    
    /**
     * Creates a Headers from a map.
     */
    public static Headers of(Map<String, String> map) {
        Builder builder = new Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        return builder.build();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Headers)) return false;
        return map.equals(((Headers) obj).map);
    }

    @Override
    public int hashCode() {
        return map.hashCode();
    }

    public static final class Builder {
        final LinkedHashMap<String, String> map = new LinkedHashMap<>();

        /**
         * Adds a header. If a header with the same name already exists, it is replaced/
         * Name is case-insensitive.
         */
        public Builder set(String name, String value) {
            if (name == null) 
                throw new IllegalArgumentException("name == null");
            if (value == null) 
                throw new IllegalArgumentException("value == null");
            removeIgnoreCase(name);
            map.put(name, value);
            return this;
        }

        /**
         * Adds a header without removing any existing headers with the same name.
         * If a header with the same name already exists, the new value overwrites it.
         */
        public Builder add(String name, String value) {
            if (name == null) 
                throw new IllegalArgumentException("name == null");
            if (value == null) 
                throw new IllegalArgumentException("value == null");
            map.put(name, value);
            return this;
        }

        /**
         * Removes all headers with the given name (case-insensitive).
         */
        public Builder remove(String name) {
            if (name == null) 
                throw new IllegalArgumentException("name == null");
            removeIgnoreCase(name);
            return this;
        }

        /**
         * Returns the value for the header with given name, or null if none.
         */
        public String get(String name) {
            if (name == null) return null;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(name)) {
                    return entry.getValue();
                }
            }
            return null;
        }

        public Headers build() {
            return new Headers(this);
        }

        private void removeIgnoreCase(String name) {
            map.entrySet().removeIf(e -> e.getKey().equalsIgnoreCase(name));
        }
    }
}
