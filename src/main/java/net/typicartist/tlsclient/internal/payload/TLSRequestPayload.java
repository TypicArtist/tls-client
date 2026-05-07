package net.typicartist.tlsclient.internal.payload;

import java.util.List;
import java.util.Map;

import net.typicartist.tlsclient.tls.CustomTLSClient;

public final class TLSRequestPayload {
    private final String requestId;
    private final String tlsClientIdentifier;
    private final CustomTLSClient customTLSClient;
    private final String requestUrl;
    private final String requestMethod;
    private final String requestBody;
    private final Map<String, String> requestHeaders;
    private final List<String> headerOrder;
    private final List<Map<String, String>> requestCookies;
    private final String sessionId;
    private final String proxyUrl;
    private final boolean followRedirects;
    private final boolean insecureSkipVerify;
    private final boolean withRandomTlsExtensionOrder;
    private final boolean forceHttp1;
    private final boolean isByteRequest;
    private final boolean isByteResponse;
    private final boolean withoutCookieJar;
    private final boolean withDebug;
    private final boolean catchPanics;
    private final boolean isRotatingProxy;
    private final int timeoutSeconds;
    private final int timeoutMilliseconds;
    private final Map<String, String> certificatePinningHosts;

    private TLSRequestPayload(Builder builder) {
        this.requestId = builder.requestId;
        this.tlsClientIdentifier = builder.tlsClientIdentifier;
        this.customTLSClient = builder.customTLSClient;
        this.requestUrl = builder.requestUrl;
        this.requestMethod = builder.requestMethod;
        this.requestBody = builder.requestBody;
        this.requestHeaders = builder.requestHeaders;
        this.headerOrder = builder.headerOrder;
        this.requestCookies = builder.requestCookies;
        this.sessionId = builder.sessionId;
        this.proxyUrl = builder.proxyUrl;
        this.followRedirects = builder.followRedirects;
        this.insecureSkipVerify = builder.insecureSkipVerify;
        this.withRandomTlsExtensionOrder = builder.withRandomTlsExtensionOrder;
        this.forceHttp1 = builder.forceHttp1;
        this.isByteRequest = builder.isByteRequest;
        this.isByteResponse = builder.isByteResponse;
        this.withoutCookieJar = builder.withoutCookieJar;
        this.withDebug = builder.withDebug;
        this.catchPanics = builder.catchPanics;
        this.isRotatingProxy = builder.isRotatingProxy;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.timeoutMilliseconds = builder.timeoutMilliseconds;
        this.certificatePinningHosts = builder.certificatePinningHosts;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getTlsClientIdentifier() {
        return tlsClientIdentifier;
    }

    public CustomTLSClient getCustomTLSClient() {
        return customTLSClient;
    }

    public String getRequestUrl() {
        return requestUrl;
    }

    public String getRequestMethod() {
        return requestMethod;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public Map<String, String> getRequestHeaders() {
        return requestHeaders;
    }

    public List<String> getHeaderOrder() {
        return headerOrder;
    }

    public List<Map<String, String>> getRequestCookies() {
        return requestCookies;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getProxyUrl() {
        return proxyUrl;
    }

    public boolean isFollowRedirects() {
        return followRedirects;
    }

    public boolean isInsecureSkipVerify() {
        return insecureSkipVerify;
    }

    public boolean isWithRandomTlsExtensionOrder() {
        return withRandomTlsExtensionOrder;
    }

    public boolean isForceHttp1() {
        return forceHttp1;
    }

    public boolean isByteRequest() {
        return isByteRequest;
    }
    
    public boolean isByteResponse() {
        return isByteResponse;
    }

    public boolean isWithoutCookieJar() {
        return withoutCookieJar;
    }

    public boolean isWithDebug() {
        return withDebug;
    }

    public boolean isCatchPanics() {
        return catchPanics;
    }

    public boolean isRotatingProxy() {
        return isRotatingProxy;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public int getTimeoutMilliseconds() {
        return timeoutMilliseconds;
    }

    public Map<String, String> getCertificatePinningHosts() {
        return certificatePinningHosts;
    }

    public static final class Builder {
        String requestId;
        String tlsClientIdentifier;
        CustomTLSClient customTLSClient;
        String requestUrl;
        String requestMethod;
        String requestBody;
        Map<String, String> requestHeaders;
        List<String> headerOrder;
        List<Map<String, String>> requestCookies;
        String sessionId;
        String proxyUrl;
        boolean followRedirects = true;
        boolean insecureSkipVerify = false;
        boolean withRandomTlsExtensionOrder = true;
        boolean forceHttp1 = false;
        boolean isByteRequest = false;
        boolean isByteResponse = false;
        boolean withoutCookieJar = false;
        boolean withDebug = false;
        boolean catchPanics = false;
        boolean isRotatingProxy = false;
        int timeoutSeconds = 30;
        int timeoutMilliseconds = 0;
        Map<String, String> certificatePinningHosts; 

        public Builder requestId(String v) {
            this.requestId = v;
            return this;
        }

        public Builder tlsClientIdentifier(String v) {
            this.tlsClientIdentifier = v;
            return this;
        }

        public Builder customTLSClient(CustomTLSClient v) {
            this.customTLSClient = v;
            return this;
        }

        public Builder requestUrl(String v) {
            this.requestUrl = v;
            return this;
        }

        public Builder requestMethod(String v) {
            this.requestMethod = v;
            return this;
        }

        public Builder requestBody(String v) {
            this.requestBody = v;
            return this;
        }

        public Builder requestHeaders(Map<String, String> v) {
            this.requestHeaders = v;
            return this;
        }

        public Builder headerOrder(List<String> v) {
            this.headerOrder = v;
            return this;
        }

        public Builder requestCookies(List<Map<String, String>> v) {
            this.requestCookies = v;
            return this;
        }

        public Builder sessionId(String v) {
            this.sessionId = v;
            return this;
        }

        public Builder proxyUrl(String v) {
            this.proxyUrl = v;
            return this;
        }

        public Builder followRedirects(boolean v) {
            this.followRedirects = v;
            return this;
        }

        public Builder insecureSkipVerify(boolean v) {
            this.insecureSkipVerify = v;
            return this;
        }

        public Builder withRandomTlsExtensionOrder(boolean v) {
            this.withRandomTlsExtensionOrder = v;
            return this;
        }

        public Builder forceHttp1(boolean v) {
            this.forceHttp1 = v;
            return this;
        }

        public Builder isByteRequest(boolean v) {
            this.isByteRequest = v;
            return this;
        }

        public Builder isByteResponse(boolean v) {
            this.isByteResponse = v;
            return this;
        }

        public Builder withoutCookieJar(boolean v) {
            this.withoutCookieJar = v;
            return this;
        }

        public Builder withDebug(boolean v) {
            this.withDebug = v;
            return this;
        }

        public Builder catchPanics(boolean v) {
            this.catchPanics = v;
            return this;
        }

        public Builder isRotatingProxy(boolean v) {
            this.isRotatingProxy = v;
            return this;
        }

        public Builder timeoutSeconds(int v) {
            this.timeoutSeconds = v;
            return this;
        }

        public Builder timeoutMilliseconds(int v) {
            this.timeoutMilliseconds = v;
            return this;
        }

        public Builder certificatePinningHosts(Map<String, String> v) {
            this.certificatePinningHosts = v;
            return this;
        }

        public TLSRequestPayload build() {
            if (requestUrl == null)
                throw new IllegalStateException("requestUrl is required");
            if (requestMethod == null)
                throw new IllegalStateException("requestMethod is required");
            return new TLSRequestPayload(this);
        }
    }
}
