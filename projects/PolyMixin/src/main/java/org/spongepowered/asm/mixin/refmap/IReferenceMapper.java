
package org.spongepowered.asm.mixin.refmap;

/**
 * Interface for reference mapper objects
 */
public interface IReferenceMapper {

    /**
     * Get whether this mapper is defaulted. Use this flag rather than reference
     * comparison to {@link ReferenceMapper#DEFAULT_MAPPER} because of
     * classloader shenanigans
     * 
     * @return true if this mapper is a defaulted mapper
     */
    public abstract boolean isDefault();
    
    /**
     * Get the resource name this refmap was loaded from (if available).
     * 
     * @return name of the resource
     */
    public abstract String getResourceName();
    
    /**
     * Get a user-readable "status" string for this refmap for use in error 
     * messages
     * 
     * @return status message
     */
    public abstract String getStatus();
    
    /**
     * Get the current context
     * 
     * @return current context key, can be null
     */
    public abstract String getContext();
    
    /**
     * Set the current remap context, can be null
     * 
     * @param context remap context
     */
    public abstract void setContext(String context);
    
    /**
     * Remap a reference for the specified owning class in the current context
     * 
     * @param className Owner class
     * @param reference Reference to remap
     * @return remapped reference, returns original reference if not remapped
     */
    public abstract String remap(String className, String reference);
    
    /**
     * Remap a reference for the specified owning class in the specified context
     * 
     * @param context Remap context to use
     * @param className Owner class
     * @param reference Reference to remap
     * @return remapped reference, returns original reference if not remapped
     */
    public abstract String remapWithContext(String context, String className, String reference);

}
