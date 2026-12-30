
package org.spongepowered.asm.mixin.injection.callback;

/**
 * Exception thrown when a consumer attemtps to call <tt>cancel()</tt> on a
 * callback not marked as <tt>cancellable</tt>.
 */
public class CancellationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public CancellationException() {
    }

    public CancellationException(String message) {
        super(message);
    }

    public CancellationException(Throwable cause) {
        super(cause);
    }

    public CancellationException(String message, Throwable cause) {
        super(message, cause);
    }
}
