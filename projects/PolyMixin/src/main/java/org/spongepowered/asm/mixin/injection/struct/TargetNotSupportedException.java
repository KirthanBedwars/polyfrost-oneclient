
package org.spongepowered.asm.mixin.injection.struct;

import org.spongepowered.asm.mixin.injection.selectors.ITargetSelector;
import org.spongepowered.asm.mixin.injection.selectors.InvalidSelectorException;

/**
 * Exception thrown when target selector is not valid for the supplied target
 * context during {@link ITargetSelector#attach}
 */
public class TargetNotSupportedException extends InvalidSelectorException {

    private static final long serialVersionUID = 1L;

    public TargetNotSupportedException(String message) {
        super(message);
    }

    public TargetNotSupportedException(Throwable cause) {
        super(cause);
    }

    public TargetNotSupportedException(String message, Throwable cause) {
        super(message, cause);
    }

}
