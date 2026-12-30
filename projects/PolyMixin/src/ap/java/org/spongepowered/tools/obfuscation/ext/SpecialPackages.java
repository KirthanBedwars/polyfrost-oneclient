
package org.spongepowered.tools.obfuscation.ext;

import java.util.HashSet;
import java.util.Set;

/**
 * Centralised registry of packages with special handling by the AP. This is
 * public and centralised
 */
public final class SpecialPackages {

    private static final Set<String> suppressWarningsForPackages = new HashSet<String>();
    
    static {
        SpecialPackages.addExcludedPackage("java.");
        SpecialPackages.addExcludedPackage("javax.");
        SpecialPackages.addExcludedPackage("sun.");
        SpecialPackages.addExcludedPackage("com.sun.");
    }
    
    private SpecialPackages() {
    }
    
    /**
     * Add a package to exclude from remapping warnings. This only suppresses
     * warnings if a mapping is not found and does not attempt to short-circuit
     * the mapping process. Thus if a mapping is present for the element in
     * question then the behaviour is preserved. Adding a package here simply
     * suppresses warnings if no mapping is found.
     * 
     * @param packageName Package name, including trailing period or slash
     */
    public static final void addExcludedPackage(String packageName) {
        String internalName = packageName.replace('.', '/');
        if (!internalName.endsWith("/")) {
            internalName += "/";
        }
        SpecialPackages.suppressWarningsForPackages.add(internalName);
    }
    
    /**
     * Check whether a package is in the exclusion set.
     * 
     * @param internalName Internal class or package name
     * @return true if warnings for the supplied package should be suppressed 
     */
    public static boolean isExcludedPackage(String internalName) {
        for (String prefix : SpecialPackages.suppressWarningsForPackages) {
            if (internalName.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

}
