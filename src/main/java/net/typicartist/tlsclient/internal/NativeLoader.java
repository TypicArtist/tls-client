package net.typicartist.tlsclient.internal;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * Detects the current OS/architecture and extracts the appropriate
 * native library from the JAR to a temporary file.
 */
public final class NativeLoader {
    private static final String RESOURCE_PREFIX = "/native/";
    private static String libraryName;

    private NativeLoader() {}

    public static String getLibraryName() {
        if (libraryName == null) {
            libraryName = resolveAndExtract();
        }
        return libraryName;
    }

    private static String resolveAndExtract() {
        String resourceName = resolveResourceName();
        return extractToTemp(resourceName);
    }

    private static String resolveResourceName() {
        String os = System.getProperty("os.name").toLowerCase();
        String arch = System.getProperty("os.arch").toLowerCase();

        boolean isArm = arch.contains("aarch64") || arch.contains("arm");

        if (os.contains("win")) {
            return "tls-client-windows-64.dll";
        } else if (os.contains("mac") || os.contains("darwin")) {
            return isArm
                ? "tls-client-darwin-arm64.dylib"
                : "tls-cleint-darwin-amd64.dylib";
        } else if (os.contains("linux")) {
            return isArm
                ? "tls-client-linux-arm64.dylib"
                : "tls-cleint-linux-amd64.dylib";
        }

        throw new UnsupportedOperationException("Unsupported platform: os=" + os + ", arch" + arch);
    }

    private static String extractToTemp(String resourceName) {
        String resource = RESOURCE_PREFIX + resourceName;

        try (InputStream in = NativeLoader.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Native library not found in JAR: " + resource);
            }

            String suffix = resourceName.substring(resourceName.lastIndexOf("."));
            File tmp = Files.createTempFile("tls-client-", suffix).toFile();
            tmp.deleteOnExit();

            Files.copy(in, tmp.toPath(), StandardCopyOption.REPLACE_EXISTING);

            return tmp.getAbsolutePath();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to extract native library: " + resourceName, e);
        }
    }
}