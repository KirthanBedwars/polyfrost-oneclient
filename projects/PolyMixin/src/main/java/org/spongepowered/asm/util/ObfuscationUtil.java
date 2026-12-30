
package org.spongepowered.asm.util;

/**
 * Utility methods for obfuscation tasks
 */
public abstract class ObfuscationUtil {
    
    /**
     * Interface for remapper proxies
     */
    public interface IClassRemapper {

        /**
         * Map type name to the new name. Subclasses can override.
         * 
         * @param typeName Class name to convert 
         * @return new name for the class
         */
        public abstract String map(String typeName);

        /**
         * Convert a mapped type name back to the original obfuscated name
         * 
         * @param typeName Class name to convert
         * @return old name for the class
         */
        public abstract String unmap(String typeName);
        
    }
    
    private ObfuscationUtil() {}
    
    /**
     * Map a descriptor using the supplied rempper
     * 
     * @param desc descriptor to remap
     * @param remapper remapper to use
     * @return mapped descriptor
     */
    public static String mapDescriptor(String desc, IClassRemapper remapper) {
        return ObfuscationUtil.remapDescriptor(desc, remapper, false);
    }
    
    /**
     * Unmap (inverse of map) a descriptor using the supplied rempper
     * 
     * @param desc descriptor to unmap
     * @param remapper remapper to use
     * @return unmapped descriptor
     */
    public static String unmapDescriptor(String desc, IClassRemapper remapper) {
        return ObfuscationUtil.remapDescriptor(desc, remapper, true);
    }
    
    private static String remapDescriptor(String desc, IClassRemapper remapper, boolean unmap) {
        StringBuilder sb = new StringBuilder();
        StringBuilder token = null;

        for (int pos = 0; pos < desc.length(); pos++) {
            char c = desc.charAt(pos);
            if (token != null) {
                if (c == ';') {
                    sb.append('L').append(ObfuscationUtil.remap(token.toString(), remapper, unmap)).append(';');
                    token = null;
                } else {
                    token.append(c);
                }
                continue;
            }
            if (c == 'L') {
                token = new StringBuilder();
            } else {
                sb.append(c);
            }
        }
        
        if (token != null) {
            throw new IllegalArgumentException("Invalid descriptor '" + desc + "', missing ';'");
        }
        
        return sb.toString();
    }

    private static Object remap(String typeName, IClassRemapper remapper, boolean unmap) {
        String result = unmap ? remapper.unmap(typeName) : remapper.map(typeName);
        return result != null ? result : typeName;
    }

}
