
package org.spongepowered.asm.mixin.throwables;

/**
 * Error to throw for required configs when initialising of the config fails
 */
public class MixinPrepareError extends MixinError {

    private static final long serialVersionUID = 1L;

    public MixinPrepareError(String message) {
        super(message);
    }

    public MixinPrepareError(Throwable cause) {
        super(cause);
    }

    public MixinPrepareError(String message, Throwable cause) {
        super(message, cause);
    }

}
