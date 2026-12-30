
package org.spongepowered.asm.mixin.transformer.ext;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.transformer.ClassInfo;

/**
 * Interface for target classes passed into transformer modules via
 * {@link IExtension}
 */
public interface ITargetClassContext {

    /**
     * Get the target class metadata
     */
    public abstract ClassInfo getClassInfo();

    /**
     * Get the class tree
     */
    public abstract ClassNode getClassNode();

}
