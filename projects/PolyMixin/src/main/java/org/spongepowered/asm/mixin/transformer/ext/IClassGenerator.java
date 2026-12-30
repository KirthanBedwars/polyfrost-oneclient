
package org.spongepowered.asm.mixin.transformer.ext;

import org.objectweb.asm.tree.ClassNode;

/**
 * Base interface for class generators
 */
public interface IClassGenerator {
    
    /**
     * Get the name of this generator for logging and auditing purposes
     */
    public abstract String getName();

    /**
     * Generate (if possible) the specified class name. The generator should
     * return <tt>null</tt> if it cannot generate the specified class, in order
     * that the next generator in the chain can process the request. The first
     * generator to return a value will halt further processing of the request.
     * 
     * @param name Class name to generate
     * @param classNode Empty ClassNode to populate
     * @return True if the class was generated
     */
    public abstract boolean generate(String name, ClassNode classNode);

}
