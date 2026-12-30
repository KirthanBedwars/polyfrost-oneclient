
package org.spongepowered.asm.service;

/**
 * Global property service
 */
public interface IGlobalPropertyService {
    
    /**
     * Resolve a property key from the service by name
     * 
     * @param name name of key to resolve
     * @return resolved key
     */
    public abstract IPropertyKey resolveKey(String name);

    /**
     * Get a value from the global property store (blackboard) and duck-type it
     * to the specified type
     * 
     * @param key blackboard key
     * @param <T> duck type
     * @return value
     */
    public abstract <T> T getProperty(IPropertyKey key);
    
    /**
     * Set the specified value in the global property store (blackboard)
     * 
     * @param key blackboard key
     * @param value new value
     */
    public abstract void setProperty(IPropertyKey key, Object value);
    
    /**
     * Get the value from the global property store (blackboard) but return
     * <tt>defaultValue</tt> if the specified key is not set.
     * 
     * @param key blackboard key
     * @param defaultValue value to return if the key is not set or is null
     * @param <T> duck type
     * @return value from blackboard or default value
     */
    public abstract <T> T getProperty(IPropertyKey key, T defaultValue);
    
    /**
     * Get a string from the global property store (blackboard), returns default
     * value if not set or null.
     * 
     * @param key blackboard key
     * @param defaultValue default value to return if the specified key is not
     *      set or is null
     * @return value from blackboard or default
     */
    public abstract String getPropertyString(IPropertyKey key, String defaultValue);

}
