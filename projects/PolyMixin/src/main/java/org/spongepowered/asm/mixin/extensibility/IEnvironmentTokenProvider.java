
package org.spongepowered.asm.mixin.extensibility;

import org.spongepowered.asm.mixin.MixinEnvironment;

/**
 * Provides a token value into the attached environment
 */
public interface IEnvironmentTokenProvider {
    
    /**
     * Default token provider priority 
     */
    public static final int DEFAULT_PRIORITY = 1000;
    
    /**
     * Get the priority for this provider, should return a priority relative to
     * {@link #DEFAULT_PRIORITY}.
     */
    public abstract int getPriority();

    /**
     * Get the value of the specified token in this environment, or return null
     * if this provider does not have a value for this token. All tokens are 
     * converted to UPPERCASE before being requested from the provider 
     * 
     * @param token Token (in upper case) to search for
     * @param env Current environment
     * @return The token value, or null if this provider does not have the token
     */
    public abstract Integer getToken(String token, MixinEnvironment env);
    
}
