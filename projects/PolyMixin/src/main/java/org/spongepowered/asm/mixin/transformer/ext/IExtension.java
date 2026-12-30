
package org.spongepowered.asm.mixin.transformer.ext;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;

/**
 * Mixin Transformer extension interface for pre- and post-processors
 */
public interface IExtension {
    
    /**
     * Check whether this extension is active for the specified environment
     * 
     * @param environment current environment
     * @return true if the module should be active in the specified environment
     */
    public abstract boolean checkActive(MixinEnvironment environment);

    /**
     * Called before the mixins are applied
     * 
     * @param context Target class context
     */
    public abstract void preApply(ITargetClassContext context);

    /**
     * Called after the mixins are applied
     * 
     * @param context Target class context
     */
    public abstract void postApply(ITargetClassContext context);

    /**
     * Called when a class needs to be exported
     * 
     * @param env Environment
     * @param name Class name
     * @param force True to export even if the current environment settings
     *      would normally disable it
     * @param classNode Class to export
     */
    public abstract void export(MixinEnvironment env, String name, boolean force, ClassNode classNode);

}
