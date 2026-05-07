package net.typicartist.tlsclient.http;

/**
 * An HTTP cookie.
 */
public final class Cookie {
    private final String name;
    private final String value;
    private final String path;
    private final String domain;
    private final String expires;
    private final String rawExpires;
    private final int maxAge;
    private final boolean secure;
    private final boolean httpOnly;
    private final int sameSite;
    private final String raw;
    private final String unparsed;

    private Cookie(Builder builder) {
        this.name = builder.name;
        this.value = builder.value;
        this.path = builder.path;
        this.domain = builder.domain;
        this.expires = builder.expires;
        this.rawExpires = builder.rawExpires;
        this.maxAge = builder.maxAge;
        this.secure = builder.secure;
        this.httpOnly = builder.httpOnly;
        this.sameSite = builder.sameSite;
        this.raw = builder.raw;
        this.unparsed = builder.unparsed;
    }

    public String name() {
        return name;
    }

    public String value() {
        return value;
    }

    public String path() {
        return path;
    }

    public String domain() {
        return domain;
    }

    public String expires() {
        return expires;
    }

    public String rawExpires() {
        return rawExpires;
    }

    public int maxAge() {
        return maxAge;
    }

    public boolean secure() {
        return secure;
    }

    public boolean httpOnly() {
        return httpOnly;
    }

    public int sameSite() {
        return sameSite;
    }

    public String raw() {
        return raw;
    }

    public String unparsed() {
        return unparsed;
    }

    @Override
    public String toString() {
        return name + "=" + value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Cookie)) return false;
        Cookie other = (Cookie) obj;
        return value.equals(other.name)
            && value.equals(other.value)
            && (domain == null ? other.domain == null : domain.equals(other.domain))
            && (path == null ? other.path == null : path.equals(other.path));  
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + value.hashCode();
        result = 31 * result + (domain != null ? domain.hashCode() : 0);
        result = 31 * result + (path != null ? path.hashCode() : 0);
        return result;
    }

    public static final class Builder {
        String name;
        String value;
        String path;
        String domain;
        String expires;
        String rawExpires;
        int maxAge;
        boolean secure;
        boolean httpOnly;
        int sameSite;
        String raw;
        String unparsed;

        public Builder name(String name) {
            if (name == null || name.isEmpty()) 
                throw new IllegalArgumentException("name is empty");
            this.name = name;
            return this;
        }

        public Builder value(String value) {
            if (value == null || value.isEmpty()) 
                throw new IllegalArgumentException("value is null");
            this.value = value;
            return this;
        }

        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public Builder domain(String domain) {
            this.domain = domain;
            return this;
        }

        public Builder expires(String expires) {
            this.expires = expires;
            return this;
        }

        public Builder rawExpires(String raw) {
            this.rawExpires = raw;
            return this;
        }

        public Builder maxAge(int maxAge) {
            this.maxAge = maxAge;
            return this;
        }

        public Builder secure(boolean secure) {
            this.secure = secure;
            return this;
        }

        public Builder httpOnly(boolean httpOnly) {
            this.httpOnly = httpOnly;
            return this;
        }

        public Builder sameSite(int sameSite) {
            this.sameSite = sameSite;
            return this;
        }

        public Builder raw(String raw) {
            this.raw = raw;
            return this;
        }

        public Builder unparsed(String unparsed) {
            this.unparsed = unparsed;
            return this;
        }

        public Cookie build() {
            if (name == null || name.isEmpty()) 
                throw new IllegalArgumentException("name is required");
            if (value == null || value.isEmpty()) 
                throw new IllegalArgumentException("value is required");
            return new Cookie(this);
        }
    }
}
