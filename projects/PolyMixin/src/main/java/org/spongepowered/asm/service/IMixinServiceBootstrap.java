
package org.spongepowered.asm.service;

/**
 * Bootstrap interface for Mixin services. Because of the nature of service
 * environments, it may be necessary to provide bootstrap logic to prepare
 * the classloader environment before the services themselves are enumerated.
 */
public interface IMixinServiceBootstrap {
    
    /**
     * Get the friendly name for the underlying service
     */
    public abstract String getName();
    
    /**
     * Get the fully qualified class name of the underlying service
     */
    public abstract String getServiceClassName();
    
    /**
     * Run bootstrap-time preparation for the underlying service 
     */
    public abstract void bootstrap();

}
