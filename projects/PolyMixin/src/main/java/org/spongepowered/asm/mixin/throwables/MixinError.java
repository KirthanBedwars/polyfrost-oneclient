
package org.spongepowered.asm.mixin.throwables;

/**
 * An internal error in mixin, not an invalid mixin or user state, but
 * something wrong in Mixin's state which isn't the user's fault
 */
public class MixinError extends Error {

    private static final long serialVersionUID = 1L;

    public MixinError() {
    }

    public MixinError(String message) {
        super(message);
    }

    public MixinError(Throwable cause) {
        super(cause);
    }

    public MixinError(String message, Throwable cause) {
        super(message, cause);
    }

}
