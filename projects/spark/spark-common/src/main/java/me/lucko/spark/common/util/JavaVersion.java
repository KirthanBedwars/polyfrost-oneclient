

package me.lucko.spark.common.util;

import org.jetbrains.annotations.VisibleForTesting;

public enum JavaVersion {
    ;

    private static final int JAVA_VERSION;
    static {
        JAVA_VERSION = parseJavaVersion(System.getProperty("java.version"));
    }

    @VisibleForTesting
    static int parseJavaVersion(String version) {
        if (version.startsWith("1.")) {
            // Java 8 and below
            return Integer.parseInt(version.substring(2, 3));
        } else {
            // Java 9 and above
            return Integer.parseInt(version.split("\\.|\\-")[0]);
        }
    }

    public static int getJavaVersion() {
        return JAVA_VERSION;
    }
}
