
package org.spongepowered.asm.service;

import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Interface for information bundle about a synthetic class provided by Mixin.
 * Specified as an interface so that existing generator structs can be decorated
 * easily.
 */
public interface ISyntheticClassInfo {

    /**
     * Get the mixin which incepted this synthetic class (if more than one mixin
     * is resposible, returns the first)
     */
    public abstract IMixinInfo getMixin();

    /**
     * Get the class name (binary name)
     */
    public abstract String getName();
    
    /**
     * Get the class name (java format)
     */
    public abstract String getClassName();

    /**
     * Get whether the synthetic class has been loaded (and therefore generated)
     */
    public abstract boolean isLoaded();

}
