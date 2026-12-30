
package org.spongepowered.asm.service;

import java.io.IOException;

import org.objectweb.asm.tree.ClassNode;

/**
 * Interface for object which can provide class bytecode
 */
public interface IClassBytecodeProvider {

    /**
     * Retrieve transformed class as an ASM tree
     * 
     * @param name full class name
     * @return tree
     * @throws ClassNotFoundException if class not found
     * @throws IOException propagated
     */
    public abstract ClassNode getClassNode(String name) throws ClassNotFoundException, IOException;

    /**
     * Retrieve transformed class as an ASM tree
     * 
     * @param name full class name
     * @param runTransformers true to run transformers when loading the class
     * @return tree
     * @throws ClassNotFoundException if class not found
     * @throws IOException propagated
     */
    public abstract ClassNode getClassNode(String name, boolean runTransformers) throws ClassNotFoundException, IOException;

}
