
package org.spongepowered.asm.mixin.injection.invoke.arg;

/**
 * Exception thrown when attempting to set an argument (via) {@link Args} which
 * is out of bounds
 */
public class ArgumentIndexOutOfBoundsException extends IndexOutOfBoundsException {

    private static final long serialVersionUID = 1L;

    public ArgumentIndexOutOfBoundsException(int index) {
        super("Argument index is out of bounds: " + index);
    }

}
