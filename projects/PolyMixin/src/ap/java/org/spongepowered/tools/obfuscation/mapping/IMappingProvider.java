
package org.spongepowered.tools.obfuscation.mapping;

import java.io.File;
import java.io.IOException;

import org.spongepowered.asm.obfuscation.mapping.common.MappingField;
import org.spongepowered.asm.obfuscation.mapping.common.MappingMethod;

/**
 * A mapping provider stores raw mapping information for use by the AP, access
 * is delegated via the environment which provides enhanced lookup functionality
 * such as resolving members recursively in super classes. The mapping provider
 * is not required to provide such functionality and merely facilitates raw
 * mapping lookups from a particular source. 
 */
public interface IMappingProvider {

    /**
     * Clear this mapping provider, used to ensure the internal data is cleared
     * before beginning a {@link #read}
     */
    public abstract void clear();

    /**
     * Returns true if this mapping provider contains no mappings
     */
    public abstract boolean isEmpty();

    /**
     * Called multiple times by the environment. This method will be called for
     * each input file specified by the user. 
     * 
     * @param input input file to read
     * @throws IOException if an error occurs reading the input file or the file
     *      does not exist or cannot be opened
     */
    public abstract void read(File input) throws IOException;

    /**
     * Retrieve a method mapping from this provider. This method should return
     * <tt>null</tt> if no mapping is found
     * 
     * @param method method to find a mapping for
     * @return mapped method or <tt>null</tt> if not found
     */
    public abstract MappingMethod getMethodMapping(MappingMethod method);

    /**
     * Retrieve a field mapping from this provider. This method should return
     * <tt>null</tt> if no mapping is found
     * 
     * @param field field to find a mapping for
     * @return mapped field or <tt>null</tt> if not found
     */
    public abstract MappingField getFieldMapping(MappingField field);

    /**
     * Retrieve a class mapping from this provider. This method should return
     * <tt>null</tt> if no mapping is found
     * 
     * @param className name of the class to find a mapping for
     * @return mapped class name or <tt>null</tt> if not found
     */
    public abstract String getClassMapping(String className);

    /**
     * Retrieve a package mapping from this provider. This method should return
     * <tt>null</tt> if no mapping is found
     * 
     * @param packageName name of the package to find a mapping for
     * @return mapped package name or <tt>null</tt> if not found
     */
    public abstract String getPackageMapping(String packageName);
    
}
