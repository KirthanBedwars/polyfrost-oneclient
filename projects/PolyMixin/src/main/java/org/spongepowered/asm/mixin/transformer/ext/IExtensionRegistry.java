
package org.spongepowered.asm.mixin.transformer.ext;

import java.util.List;

import org.spongepowered.asm.service.ISyntheticClassRegistry;

/**
 * Interface for the mixin Extensions registry
 */
public interface IExtensionRegistry {

    /**
     * Get all extensions
     */
    public abstract List<IExtension> getExtensions();

    /**
     * Get all active extensions
     */
    public abstract List<IExtension> getActiveExtensions();

    /**
     * Get a specific extension
     * 
     * @param extensionClass extension class to look up
     * @param <T> extension type
     * @return extension instance or null
     */
    public abstract <T extends IExtension> T getExtension(Class<? extends IExtension> extensionClass);

    /**
     * Get the synthetic class registry
     */
    public abstract ISyntheticClassRegistry getSyntheticClassRegistry();

}
