
package org.spongepowered.asm.mixin.transformer.ext;

import org.objectweb.asm.tree.ClassNode;

/**
 * Interface to allow the hot-swap agent to be loaded on-demand
 */
public interface IHotSwap {

    /**
     * Registers a mixin class with the agent.
     *
     * <p>This is needed as the mixin needs to be loaded to be redefined.</p>
     *
     * @param name Fully qualified name of the mixin class
     */
    public abstract void registerMixinClass(String name);

    /**
     * Registers a class targeted by at least one mixin.
     *
     * <p>This is used to rollback the target class to a state before the
     * mixins were applied.</p>
     *
     * @param name Name of the class
     * @param classNode ASM tree of the class before mixins have been applied
     */
    public abstract void registerTargetClass(String name, ClassNode classNode);

}
