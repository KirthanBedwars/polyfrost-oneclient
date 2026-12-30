
package org.spongepowered.asm.mixin.injection.invoke.arg;

/**
 * Exception thrown when varargs array passed into {@link Args#setAll}
 * is of a different length than the args
 */
public class ArgumentCountException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    public ArgumentCountException(int received, int expected, String desc) {
        super("Invalid number of arguments for setAll, received " + received + " but expected " + expected + ": " + desc);
    }

}
