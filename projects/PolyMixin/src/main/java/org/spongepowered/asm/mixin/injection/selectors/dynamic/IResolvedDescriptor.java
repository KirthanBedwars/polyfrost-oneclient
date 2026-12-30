
package org.spongepowered.asm.mixin.injection.selectors.dynamic;

import java.util.List;

import org.objectweb.asm.Type;
import org.spongepowered.asm.util.Quantifier;
import org.spongepowered.asm.util.asm.IAnnotationHandle;

/**
 * A resolved descriptor, or rather the result of resolving a descriptor. If the
 * descriptor was not resolved then {@link #isResolved} returns <tt>false</tt>.
 */
public interface IResolvedDescriptor {
    
    /**
     * Get whether the descriptor was successfully resolved
     */
    public abstract boolean isResolved();

    /**
     * Get the resolved descriptor, or null if the descriptor was not resolved
     */
    public abstract IAnnotationHandle getAnnotation();

    /**
     * Get information about the resolution process (eg. visited implicit
     * coordinates) as a human-readable string for inclusion in error messages.
     */
    public abstract String getResolutionInfo();

    /**
     * Get the ID of the resolved descriptor, should match the query
     */
    public abstract String getId();

    /**
     * Get the owner from the resolved descriptor, returns <tt>void</tt> if the
     * descriptor was not resolved.
     */
    public abstract Type getOwner();

    /**
     * Get the name from the resolved descriptor, returns an empty string if the
     * descriptor was not resolved.
     */
    public abstract String getName();

    /**
     * Get the arguments from the resolved descriptor, returns an empty array if
     * the descriptor was not resolved.
     */
    public abstract Type[] getArgs();

    /**
     * Get the return type from the resolved descriptor, returns <tt>void</tt>
     * if the descriptor was not resolved.
     */
    public abstract Type getReturnType();
    
    /**
     * Get the specified matches values from the resolved descriptor.
     */
    public abstract Quantifier getMatches();
    
    /**
     * Get the values specified for next, if any
     */
    public abstract List<IAnnotationHandle> getNext();

}
