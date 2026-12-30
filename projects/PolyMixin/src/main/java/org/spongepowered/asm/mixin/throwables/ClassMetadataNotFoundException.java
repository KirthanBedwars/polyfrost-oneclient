
package org.spongepowered.asm.mixin.throwables;

import org.spongepowered.asm.mixin.extensibility.IActivityContext;
import org.spongepowered.asm.mixin.transformer.ClassInfo;

/**
 * Since it's inconvenient to throw the (checked) {@link ClassNotFoundException}
 * this exception can be selectively thrown when {@link ClassInfo#forName}
 * returns <tt>null</tt> (indicating class couldn't be loaded or was not found)
 * in situations where we actually care about it failing and want to throw
 * something.
 */
public class ClassMetadataNotFoundException extends MixinException {

    private static final long serialVersionUID = 1L;

    public ClassMetadataNotFoundException(String message) {
        super(message);
    }

    public ClassMetadataNotFoundException(String message, IActivityContext context) {
        super(message, context);
    }

    public ClassMetadataNotFoundException(Throwable cause) {
        super(cause);
    }

    public ClassMetadataNotFoundException(Throwable cause, IActivityContext context) {
        super(cause, context);
    }

    public ClassMetadataNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ClassMetadataNotFoundException(String message, Throwable cause, IActivityContext context) {
        super(message, cause, context);
    }

}
