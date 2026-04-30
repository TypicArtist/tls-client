package net.typicartist.tlsclient;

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
    private final List<String> certCompressinAlgos;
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
        this.certCompressinAlgos = builder.certCompressinAlgos;
        this.pseudoHeaderOrder = builder.pseudoHeaderOrder;
        this.connectionFlow = builder.connectionFlow;
        this.priorityFrames = builder.priorityFrames;
    }

    public String getJa3String() {
        return ja3String;
    }

    public H2Settings getH2Settings() {
        return h2Settings;
    }

    public List<String> getH2SettingsOrder() {
        return h2SettingsOrder;
    }

    public List<String> getSupportedSignatureAlgorithms() {
        return supportedSignatureAlgorithms;
    }

    public List<String> getSupportedVersions() {
        return supportedVersions;
    }

    public List<String> getKeyShareCurves() {
        return keyShareCurves;
    }

    public List<String> getCertCompressinAlgos() {
        return certCompressinAlgos;
    }

    public List<String> getPseudoHeaderOrder() {
        return pseudoHeaderOrder;
    }

    public int getConnectionFlow() {
        return connectionFlow;
    }

    public List<String> getPriorityFrames() {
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

        public int getHeaderTableSize() {
            return headerTableSize;
        }

        public int getMaxConcurrentStreams() {
            return maxConcurrentStreams;
        }

        public int getInitialWindowSize() {
            return initialWindowSize;
        }

        public int getMaxHeaderListSize() {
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
        List<String> certCompressinAlgos;
        List<String> pseudoHeaderOrder;
        int connectionFlow;
        List<String> priorityFrames;

        public Builder setJa3String(String ja3String) {
            this.ja3String = ja3String;
            return this;
        }

        public Builder setH2Settings(H2Settings h2Settings) {
            this.h2Settings = h2Settings;
            return this;
        }

        public Builder setH2SettingsOrder(List<String> order) {
            this.h2SettingsOrder = order;
            return this;
        }

        public Builder setSupportedSignatureAlgorithms(List<String> algorithms) {
            this.supportedSignatureAlgorithms = algorithms;
            return this;
        }

        public Builder setSupportedVersions(List<String> versions) {
            this.supportedVersions = versions;
            return this;
        }

        public Builder setKeyShareCurves(List<String> curves) {
            this.keyShareCurves = curves;
            return this;
        }

        public Builder setCertCompressinAlgos(List<String> algos) {
            this.certCompressinAlgos = algos;
            return this;
        }

        public Builder setPseudoHeaderOrder(List<String> order) {
            this.pseudoHeaderOrder = order;
            return this;
        }

        public Builder setConnectionFlow(int connectionFlow) {
            this.connectionFlow = connectionFlow;
            return this;
        }

        public Builder setPriorityFrames(List<String> frames) {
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
