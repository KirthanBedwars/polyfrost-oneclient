
package org.spongepowered.asm.mixin.injection.throwables;

import org.spongepowered.asm.mixin.injection.struct.InjectorGroupInfo;

/**
 * Thrown when an injector group fails an injection check
 */
public class InjectionValidationException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    private final InjectorGroupInfo group;
    
    public InjectionValidationException(InjectorGroupInfo group, String message) {
        super(message);
        this.group = group;
    }
    
    public InjectorGroupInfo getGroup() {
        return this.group;
    }
    
}
