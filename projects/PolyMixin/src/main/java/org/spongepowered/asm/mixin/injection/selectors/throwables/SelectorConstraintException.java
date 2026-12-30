
package org.spongepowered.asm.mixin.injection.selectors.throwables;

import org.spongepowered.asm.mixin.injection.selectors.ITargetSelector;

/**
 * Exception to be thrown when a {@link ITargetSelector target selector} 
 * {@link ITargetSelector#getMinMatchCount min} or
 * {@link ITargetSelector#getMaxMatchCount max} constraint is not met when
 * running the selector 
 */
public class SelectorConstraintException extends SelectorException {

    private static final long serialVersionUID = 1L;
    
    public SelectorConstraintException(ITargetSelector selector, String message) {
        super(selector, message);
    }

    public SelectorConstraintException(ITargetSelector selector, Throwable cause) {
        super(selector, cause);
    }

    public SelectorConstraintException(ITargetSelector selector, String message, Throwable cause) {
        super(selector, message, cause);
    }

}
