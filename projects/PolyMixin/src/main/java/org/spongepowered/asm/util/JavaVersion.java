
package org.spongepowered.asm.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Small helper to resolve the current java version
 */
public abstract class JavaVersion {
    
    /**
     * Version number for Java 6
     */
    public static final double JAVA_6 = 1.6;
    
    /**
     * Version number for Java 7
     */
    public static final double JAVA_7 = 1.7;
    
    /**
     * Version number for Java 8
     */
    public static final double JAVA_8 = 1.8;
    
    /**
     * Version number for Java 9
     */
    public static final double JAVA_9 = 9.0;
    
    /**
     * Version number for Java 10
     */
    public static final double JAVA_10 = 10.0;
    
    /**
     * Version number for Java 11
     */
    public static final double JAVA_11 = 11.0;
    
    /**
     * Version number for Java 12
     */
    public static final double JAVA_12 = 12.0;
    
    /**
     * Version number for Java 13
     */
    public static final double JAVA_13 = 13.0;
    
    /**
     * Version number for Java 14
     */
    public static final double JAVA_14 = 14.0;
    
    /**
     * Version number for Java 15
     */
    public static final double JAVA_15 = 15.0;
    
    /**
     * Version number for Java 16
     */
    public static final double JAVA_16 = 16.0;
    
    /**
     * Version number for Java 17
     */
    public static final double JAVA_17 = 17.0;
    
    /**
     * Version number for Java 18
     */
    public static final double JAVA_18 = 18.0;
    
    private static double current = 0.0;
    
    private JavaVersion() {}
    
    /**
     * Get the current java version, calculates if necessary
     */
    public static double current() {
        if (JavaVersion.current == 0.0) {
            JavaVersion.current = JavaVersion.resolveCurrentVersion();
        }
        return JavaVersion.current;
    }

    private static double resolveCurrentVersion() {
        String version = System.getProperty("java.version");
        Matcher decimalMatcher = Pattern.compile("[0-9]+\\.[0-9]+").matcher(version);
        if (decimalMatcher.find()) {
            return Double.parseDouble(decimalMatcher.group());
        }
        Matcher numberMatcher = Pattern.compile("[0-9]+").matcher(version);
        if (numberMatcher.find()) {
            return Double.parseDouble(numberMatcher.group());
        }
        return 1.6;
    }

}
