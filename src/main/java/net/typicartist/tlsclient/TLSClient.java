package net.typicartist.tlsclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import net.typicartist.tlsclient.internal.NativeLoader;
import net.typicartist.tlsclient.internal.RealCall;

/**
 * The main TLS-aware HTTP client.
 * 
 * <pre>{@code
 * TLSClient client = TLSClient.newBuilder()
 *      .tlsIdentifier(TLSIdentifier.CHROME_124)
 *      .build();
 * 
 * Request request = new Request.Builder()
 *      .url("https://example.com")
 *      .get()
 *      .build();
 * 
 * Response response = client.newCall(request).execute();
 * }</pre>
 */
public final class TLSClient {
    private final TLSIdentifier tlsIdentifier;
    private final CustomTLSClient customTlsClient;
    private final int timeoutSeconds;
    private final int timeoutMilliseconds;
    private final boolean followRedirects;
    private final boolean insecureSkipVerify;
    private final boolean withRandomTlsExtensionOrder;
    private final boolean forceHttp1;
    private final boolean withoutCookieJar;
    private final boolean withDebug;
    private final boolean catchPanics;
    private final String proxyUrl;
    private final boolean isRotatingProxy;
    private final Map<String, String> certificatePinningHosts;
    private final List<Interceptor> interceptors;
    private final ExecutorService dispatcher;

    static {
        NativeLoader.getLibraryName();
    }

    private TLSClient(Builder builder) {
        this.tlsIdentifier = builder.tlsIdentifier;
        this.customTlsClient = builder.customTLSClient;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.timeoutMilliseconds = builder.timeoutMilliseconds;
        this.followRedirects = builder.followRedirects;
        this.insecureSkipVerify = builder.insecureSkipVerify;
        this.withRandomTlsExtensionOrder = builder.withRandomTlsExtensionOrder;
        this.forceHttp1 = builder.forceHttp1;
        this.withoutCookieJar = builder.withoutCookieJar;
        this.withDebug = builder.withDebug;
        this.catchPanics = builder.catchPanics;
        this.proxyUrl = builder.proxyUrl;
        this.isRotatingProxy = builder.isRotatingProxy;
        this.certificatePinningHosts = builder.certificatePinningHosts != null
            ? Collections.unmodifiableMap(new LinkedHashMap<>(builder.certificatePinningHosts))
            : Collections.emptyMap();
        this.interceptors = Collections.unmodifiableList(new ArrayList<>(builder.interceptors));
        this.dispatcher = builder.dispatcher != null
            ? builder.dispatcher
            : Executors.newCachedThreadPool();
    }

    // -- Public API -------------------------------------------------

    public Call newCall(Request request) {
        return new RealCall(this, request, null);
    }

    public Session newSession() {
        return new Session(this, UUID.randomUUID().toString());
    }

    // -- Internal use (called from RealCall / Session) --------------

    public Call newSessionCall(Request request, String sessionId) {
        return new RealCall(this, request, sessionId);
    }

    // -- Getters ----------------------------------------------------
    public TLSIdentifier tlsIdentifier() {
        return tlsIdentifier;
    }

    public CustomTLSClient customTLSClient() {
        return customTlsClient;
    }

    public int timeoutSeconds() {
        return timeoutSeconds;
    }

    public int timeoutMilliseconds() {
        return timeoutMilliseconds;
    }

    public boolean followRedirects() {
        return followRedirects;
    }

    public boolean insecureSkipVerify() {
        return insecureSkipVerify;
    }

    public boolean withRandomTlsExtensionOrder() {
        return withRandomTlsExtensionOrder;
    }

    public boolean forceHttp1() {
        return forceHttp1;
    }

    public boolean withoutCookieJar() {
        return withoutCookieJar;
    }

    public boolean withDebug() {
        return withDebug;
    }

    public boolean catchPanics() {
        return catchPanics;
    }

    public String proxyUrl() {
        return proxyUrl;
    }

    public boolean isRotatingProxy() {
        return isRotatingProxy;
    }

    public Map<String, String> certificatePinningHosts() {
        return certificatePinningHosts;
    }

    public List<Interceptor> interceptors() {
        return interceptors;
    }

    public ExecutorService dispatcher() {
        return dispatcher;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    // -- Builder ----------------------------------------------------

    public static final class Builder {
        TLSIdentifier tlsIdentifier = TLSIdentifier.CHROME_103;
        CustomTLSClient customTLSClient = null;
        int timeoutSeconds = 30;
        int timeoutMilliseconds = 0;
        boolean followRedirects = true;
        boolean insecureSkipVerify = false;
        boolean withRandomTlsExtensionOrder = true;
        boolean forceHttp1 = false;
        boolean withoutCookieJar = false;
        boolean withDebug = false;
        boolean catchPanics = false;
        String proxyUrl = null;
        boolean isRotatingProxy = false;
        Map<String, String> certificatePinningHosts = null;
        List<Interceptor> interceptors = new ArrayList<>();
        ExecutorService dispatcher = null;

        public Builder tlsIdentifier(TLSIdentifier id) {
            this.tlsIdentifier = id;
            this.customTLSClient = null;
            return this;
        }

        public Builder customTLSClient(CustomTLSClient custom) {
            this.customTLSClient = custom;
            this.tlsIdentifier = null;
            return this;
        }

        public Builder timeoutSeconds(int v) {
            this.timeoutSeconds = v;
            return this;
        }

        public Builder timeoutMilliseconds() {
            this.timeoutMilliseconds;
            return this;
        }

        public Builder followRedirects() {
            this.followRedirects;
            return this;
        }

        public Builder insecureSkipVerify() {
            this.insecureSkipVerify;
            return this;
        }

        public Builder withRandomTlsExtensionOrder() {
            this.withRandomTlsExtensionOrder;
            return this;
        }

        public Builder forceHttp1() {
            this.forceHttp1;
            return this;
        }

        public Builder withoutCookieJar() {
            this.withoutCookieJar;
            return this;
        }

        public Builder withDebug() {
            this.withDebug;
            return this;
        }

        public Builder catchPanics() {
            this.catchPanics;
            return this;
        }

        public Builder proxyUrl() {
            this.proxyUrl;
            return this;
        }

        public Builder isRotationProxy() {
            this.isRotationProxy;
            return this;
        }

        public Builder certificatePinningHosts() {
            this.certificatePinningHosts;
            return this;
        }

        public Builder interceptors() {
            this.nterceptors;
            return this;
        }

        public Builder dispatcher() {
            this.dispatcher;
            return this;
        }
    }
}
