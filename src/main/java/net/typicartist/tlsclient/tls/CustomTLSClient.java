package net.typicartist.tlsclient.tls;

import java.util.List;

/**
 * A fully custom TLS client configuiration.
 * Use this instead of TLSIdentifier when you need full control over TLS fingerprinting.
 */
public final class CustomTLSClient {
    private final String ja3String;
    private final H2Settings h2Settings;
    private final List<String> h2SettingsOrder;
    private final List<String> supportedSignatureAlgorithms;
    private final List<String> supportedVersions;
    private final List<String> keyShareCurves;
    private final List<String> certCompressionAlgos;
    private final List<String> pseudoHeaderOrder;
    private final int connectionFlow;
    private final List<String> priorityFrames;
    
    private CustomTLSClient(Builder builder) {
        this.ja3String = builder.ja3String;
        this.h2Settings = builder.h2Settings;
        this.h2SettingsOrder = builder.h2SettingsOrder;
        this.supportedSignatureAlgorithms = builder.supportedSignatureAlgorithms;
        this.supportedVersions = builder.supportedVersions;
        this.keyShareCurves = builder.keyShareCurves;
        this.certCompressionAlgos = builder.certCompressionAlgos;
        this.pseudoHeaderOrder = builder.pseudoHeaderOrder;
        this.connectionFlow = builder.connectionFlow;
        this.priorityFrames = builder.priorityFrames;
    }

    public String ja3String() {
        return ja3String;
    }

    public H2Settings h2Settings() {
        return h2Settings;
    }

    public List<String> h2SettingsOrder() {
        return h2SettingsOrder;
    }

    public List<String> supportedSignatureAlgorithms() {
        return supportedSignatureAlgorithms;
    }

    public List<String> supportedVersions() {
        return supportedVersions;
    }

    public List<String> keyShareCurves() {
        return keyShareCurves;
    }

    public List<String> certCompressionAlgos() {
        return certCompressionAlgos;
    }

    public List<String> pseudoHeaderOrder() {
        return pseudoHeaderOrder;
    }

    public int connectionFlow() {
        return connectionFlow;
    }

    public List<String> priorityFrames() {
        return priorityFrames;
    }

    /**
     * HTTP/2 settings.
     */
    public static final class H2Settings {
        private final int headerTableSize;
        private final int maxConcurrentStreams;
        private final int initialWindowSize;
        private final int maxHeaderListSize;

        public H2Settings(int headerTableSize, int maxConcurrentStreams, int initialWindowSize, int maxHeaderListSize) {
            this.headerTableSize = headerTableSize;
            this.maxConcurrentStreams = maxConcurrentStreams;
            this.initialWindowSize = initialWindowSize;
            this.maxHeaderListSize = maxHeaderListSize;
        }

        public int headerTableSize() {
            return headerTableSize;
        }

        public int maxConcurrentStreams() {
            return maxConcurrentStreams;
        }

        public int initialWindowSize() {
            return initialWindowSize;
        }

        public int maxHeaderListSize() {
            return maxHeaderListSize;
        }
    }

    public static final class Builder {
        String ja3String;
        H2Settings h2Settings;
        List<String> h2SettingsOrder;
        List<String> supportedSignatureAlgorithms;
        List<String> supportedVersions;
        List<String> keyShareCurves;
        List<String> certCompressionAlgos;
        List<String> pseudoHeaderOrder;
        int connectionFlow;
        List<String> priorityFrames;

        public Builder ja3String(String ja3String) {
            this.ja3String = ja3String;
            return this;
        }

        public Builder h2Settings(H2Settings h2Settings) {
            this.h2Settings = h2Settings;
            return this;
        }

        public Builder h2SettingsOrder(List<String> order) {
            this.h2SettingsOrder = order;
            return this;
        }

        public Builder supportedSignatureAlgorithms(List<String> algorithms) {
            this.supportedSignatureAlgorithms = algorithms;
            return this;
        }

        public Builder supportedVersions(List<String> versions) {
            this.supportedVersions = versions;
            return this;
        }

        public Builder keyShareCurves(List<String> curves) {
            this.keyShareCurves = curves;
            return this;
        }

        public Builder certCompressionAlgos(List<String> algos) {
            this.certCompressionAlgos = algos;
            return this;
        }

        public Builder pseudoHeaderOrder(List<String> order) {
            this.pseudoHeaderOrder = order;
            return this;
        }

        public Builder connectionFlow(int connectionFlow) {
            this.connectionFlow = connectionFlow;
            return this;
        }

        public Builder priorityFrames(List<String> frames) {
            this.priorityFrames = frames;
            return this;
        }

        public CustomTLSClient build() {
            if (ja3String == null || ja3String.isEmpty())
                throw new IllegalStateException("ja3String is required");
            return new CustomTLSClient(this);
        }
    }
}
