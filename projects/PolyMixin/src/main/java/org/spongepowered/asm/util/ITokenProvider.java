
package org.spongepowered.asm.util;

/**
 * Agent which can supply token values to a
 * {@link org.spongepowered.asm.util.ConstraintParser.Constraint}.
 */
public interface ITokenProvider {

    /**
     * Get a token value from this provider
     * 
     * @param token Token to fetch
     * @return token value or null if the token is not provided by this provider
     */
    public abstract Integer getToken(String token);

}
