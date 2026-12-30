
package org.spongepowered.asm.mixin.injection.throwables;

import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.refmap.IMixinContext;

/**
 * Thrown when an injection point cannot be parsed due to invalid data
 */
public class InvalidInjectionPointException extends InvalidInjectionException {

    private static final long serialVersionUID = 2L;
    
    public InvalidInjectionPointException(IMixinContext context, String format, Object... args) {
        super(context, String.format(format, args));
    }
    
    public InvalidInjectionPointException(InjectionInfo info, String format, Object... args) {
        super(info, String.format(format, args));
    }
    
    public InvalidInjectionPointException(IMixinContext context, Throwable cause, String format, Object... args) {
        super(context, String.format(format, args), cause);
    }

    public InvalidInjectionPointException(InjectionInfo info, Throwable cause, String format, Object... args) {
        super(info, String.format(format, args), cause);
    }
    
}
