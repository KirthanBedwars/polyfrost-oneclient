
package org.spongepowered.asm.service;

import org.objectweb.asm.tree.ClassNode;

/**
 * Adapter interface for tree class transformers. Legacy class transformers
 * operate on ASM tree structures (ClassNode).
 */
public interface ITreeClassTransformer extends ITransformer {

    /**
     * Transform a class in byte array form.
     * 
     * @param name Class original name
     * @param transformedName Class name after being processed by the class name
     *      transformer
     * @param classNode class tree
     * @return true if transformations were applied
     */
    public abstract boolean transformClassNode(String name, String transformedName, ClassNode classNode);

}
