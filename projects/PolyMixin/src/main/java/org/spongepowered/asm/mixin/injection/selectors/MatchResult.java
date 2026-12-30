
package org.spongepowered.asm.mixin.injection.selectors;

/**
 * Result of a {@link ITargetSelector target selector} <em>match</em> operation
 * which describes the type of match. 
 */
public enum MatchResult {

    /**
     * No result, the selector does not match the candidate
     */
    NONE,
    
    /**
     * Matches only in the weakest sense, use this result only if all else fails
     * and nothing else matches at all 
     */
    WEAK,
    
    /**
     * A confident match, but not an exact match. It may be that other optional
     * parts of the selector did not match the candidate. For example this could
     * mean that the selector matched case-insensitively. This is the best
     * result if an {@link #EXACT_MATCH} match is not found.
     */
    MATCH,
    
    /**
     * All parts, including optional parts of the selector matched the candidate
     * and this result is the best. If more than one <tt>EXACT_MATCH</tt> is
     * returned from a query, the first one should be used.
     */
    EXACT_MATCH;
    
    
    /**
     * Get whether this match level represents a level which is the
     * same or greater than the supplied level
     * 
     * @param other level to compare to
     * @return true if greater or equal
     */
    public boolean isAtLeast(MatchResult other) {
        return other == null || other.ordinal() <= this.ordinal();
    }
    
    /**
     * Get whether this match succeeded
     */
    public boolean isMatch() {
        return this.ordinal() >= MatchResult.MATCH.ordinal();
    }
    
    /**
     * Get whether this is an exact match
     */
    public boolean isExactMatch() {
        return this == MatchResult.EXACT_MATCH;
    }
    
}
