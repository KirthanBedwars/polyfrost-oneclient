
package org.spongepowered.asm.mixin.refmap;

import org.spongepowered.asm.mixin.MixinEnvironment.Option;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.ext.Extensions;

/**
 * Context for performing reference mapping
 */
public interface IMixinContext {
    
    /**
     * Get the mixin info
     */
    public abstract IMixinInfo getMixin();
    
    /**
     * Get the mixin transformer extension manager
     */
    public abstract Extensions getExtensions();
    
    /**
     * Get the mixin class name
     * 
     * @return the mixin class name
     */
    public abstract String getClassName();

    /**
     * Get the internal mixin class name
     * 
     * @return internal class name
     */
    public abstract String getClassRef();

    /**
     * Get the internal name of the target class for this context
     * 
     * @return internal target class name
     */
    public abstract String getTargetClassRef();

    /**
     * Get the reference mapper for this mixin
     * 
     * @return ReferenceMapper instance (can be null)
     */
    public abstract IReferenceMapper getReferenceMapper();

    /**
     * Retrieve the value of the specified <tt>option</tt> from the environment
     * this mixin belongs to.
     * 
     * @param option option to check
     * @return option value
     */
    public abstract boolean getOption(Option option);

    /**
     * Get the priority of the mixin
     */
    public abstract int getPriority();

}
