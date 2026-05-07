package net.typicartist.tlsclient.tls;

/**
 * Predefined TLS client identifiers for browser fingerprint spoofing.
 */
public enum TLSIdentifier {
    CHROME_103("chrome_103"),
    
    FIREFOX_102("firefox_102"),

    OPERA_89("opera_89"),

    SAFARI_15_3("safari_15_3"),
    
    OKHTTP4_9("okhttp4_9"),

    MMS_IOS("mms_ios"),

    ZALANDO_ANDROID_MOBILE("zalando_android_mobile"),

    NIKE_IOS_MOBILE("nike_ios_mobile"),

    CLOUDSCRAPER("cloudscraper"),

    MESH_IOS("mesh_ios");

    private final String value;

    TLSIdentifier(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
