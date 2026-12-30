
package org.spongepowered.tools.obfuscation.interfaces;

import java.util.Collection;

import javax.lang.model.element.TypeElement;

import org.spongepowered.tools.obfuscation.mirror.AnnotationHandle;
import org.spongepowered.tools.obfuscation.mirror.TypeHandle;

/**
 * A mixin validator module, basically just a way of making the various sanity
 * checks modular
 */
public interface IMixinValidator {
    
    /**
     * Validation pass
     */
    public enum ValidationPass {
        EARLY,
        LATE,
        FINAL
    }
    
    /**
     * Validate all the things, return false to halt processing of further
     * validators. Raise compiler errors/warnings directly.
     * @param pass current validation pass
     * @param mixin Mixin being validated
     * @param annotation Mixin annotation
     * @param targets Mixin targets
     * 
     * @return False to halt processing of further validators
     */
    public abstract boolean validate(ValidationPass pass, TypeElement mixin, AnnotationHandle annotation, Collection<TypeHandle> targets);

}
