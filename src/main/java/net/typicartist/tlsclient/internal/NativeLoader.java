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
    public enum BuildType {
        STANDARD, // tls-client-{os}-{arch}-{version}.{ext}
        XGO       // tls-client-xgo-{os}-{arch}-{version}.{ext}
    }

    private static final String RESOURCE_PREFIX = "/native/";
    private static String libraryName;
    private static BuildType buildType = BuildType.STANDARD;

    private NativeLoader() {}

    public static void setBuildType(BuildType type) {
        if (libraryName != null) {
            throw new IllegalStateException("BuildType must be set before the library is loaded");
        }
        buildType = type;
    }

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
        String v = TLSClientLib.VERSION;

        boolean isArm = arch.contains("aarch64") || arch.contains("arm");

        return buildType == BuildType.XGO
            ? resolveXgo(os, arch, isArm, v)
            : resolveStandard(os, arch, isArm, v);
    }

    // -- Standard ---------------------------------------------------

    private static String resolveStandard(String os, String arch, boolean isArm, String v) {
        if (os.contains("win")) {
            return arch.contains("64")
                ? "tls-client-windows-64-" + v + ".dll"
                : "tls-client-windows-32-" + v + ".dll";
        } else if (os.contains("mac") || os.contains("darwin")) {
            return isArm
                ? "tls-cleint-darwin-arm64.dylib"
                : "tls-cleint-darwin-amd64.dylib";
        } else if (os.contains("linux")) {
            if (isArm) {
                boolean isArmV7 = arch.contains("v7") || ((arch.contains("arm")) && !arch.contains("64"));

                return isArmV7
                    ? "tls-client-linux-armv7.so"
                    : "tls-cleint-linux-arm64.so";
            }
            return isAlpine()
                ? "tls-client-linux-alpine-amd64-" + v + ".so"
                : "tls-client-linux-ubuntu-amd64-" + v + ".so";
        }

        throw new UnsupportedOperationException(
            "Unsupported platform: os=" + os + ", arch" + arch
        );
    }

    // -- XGO --------------------------------------------------------

    private static String resolveXgo(String os, String arch, boolean isArm, String v) {
        String prefix = "tls-client-xgo-" + v + "-";

        if (os.contains("win")) {
            return arch.contains("64")
                ? prefix + "windows-amd64.dll"
                : prefix + "windows-386.dll";
        } else if (os.contains("mac") || os.contains("darwin")) {
            return isArm
                ? prefix + "darwin-arm64.dylib"
                : prefix + "darwin-amd64.dylib";
        } else if (os.contains("linux")) {
            if (arch.contains("aarch64") || arch.contains("arm64")) {
                return prefix + "linux-arm64.so";
            } else if (arch.contains("armv7") || arch.contains("arm-7")) {
                return prefix + "linux-arm-7.so";
            } else if (arch.contains("armv6") || arch.contains("arm-6")) {
                return prefix + "linux-arm-6.so";
            } else if (arch.contains("armv5") || arch.contains("arm-5")) {
                return prefix + "linux-arm-5.so";
            } else if (arch.contains("ppc64le")) {
                return prefix + "linux-ppc64le.so";
            } else if (arch.contains("riscv64")) {
                return prefix + "linux-riscv64.so";
            } else if (arch.contains("s390x")) {
                return prefix + "linux-s390x.so";
            } else if (arch.contains("386")) {
                return prefix + "linux-386.so";
            }
            return prefix + "linux-amd64.so";
        }

        throw new UnsupportedOperationException(
            "Unsupported platform: os=" + os + ", arch" + arch
        );
    }

    /**
     * Detects if the current Linux environment is Alpine Linux.
     */
    private static boolean isAlpine() {
        return new File("/etc/alpine-release").exists();
    }

    private static String extractToTemp(String resourceName) {
        String resource = RESOURCE_PREFIX + resourceName;

        try (InputStream in = NativeLoader.class.getResourceAsStream(resource)) {
            if (in == null)
                throw new IllegalStateException("Native library not found in JAR: " + resource);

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