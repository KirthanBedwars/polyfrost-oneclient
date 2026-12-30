
package org.spongepowered.asm.mixin.injection.selectors;

import org.spongepowered.asm.mixin.throwables.MixinException;

/**
 * Exception to be thrown from {@link ITargetSelector#validate} when a target
 * selector fails verification
 */
public class InvalidSelectorException extends MixinException {

    private static final long serialVersionUID = 1L;

    public InvalidSelectorException(String message) {
        super(message);
    }

    public InvalidSelectorException(Throwable cause) {
        super(cause);
    }

    public InvalidSelectorException(String message, Throwable cause) {
        super(message, cause);
    }

}
