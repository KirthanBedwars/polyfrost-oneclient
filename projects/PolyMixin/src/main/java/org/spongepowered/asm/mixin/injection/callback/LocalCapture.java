
package org.spongepowered.asm.mixin.injection.callback;

/**
 * Specifies the behaviour for capturing local variables at an injection point.
 * 
 * <p>Since local capture relies on calculating the local variable table for the
 * target method it is disabled by default for performance reasons. When
 * capturing is enabled, local variables are passed to the handler method after
 * the {@link CallbackInfo} argument. Since it is entirely possible for another
 * transformer to make an incompatible change to the the local variable table at
 * run time, the purpose of this enum is to specify the behaviour for local
 * capture and the type of recovery to be performed when an incompatible change
 * is detected.</p>
 */
public enum LocalCapture {
    
    /**
     * Do not capture locals, this is the default behaviour
     */
    NO_CAPTURE(false, false),
    
    /**
     * Do not capture locals. Print the expected method signature to stderr
     * instead.
     */
    PRINT(false, true),

    /**
     * Capture locals. If the calculated locals are different from the expected
     * values, log a warning and skip this injection.
     */
    CAPTURE_FAILSOFT,
    
    /**
     * Capture locals. If the calculated locals are different from the expected
     * values, throw an {@link Error}.
     */
    CAPTURE_FAILHARD,
    
    /**
     * Capture locals. If the calculated locals are different from the expected
     * values, generate a method stub containing an exception. This will allow
     * normal execution to continue unless the callback is encountered.
     */
    CAPTURE_FAILEXCEPTION;
    
    private final boolean captureLocals;
    
    private final boolean printLocals;
    
    private LocalCapture() {
        this(true, false);
    }

    private LocalCapture(boolean captureLocals, boolean printLocals) {
        this.captureLocals = captureLocals;
        this.printLocals = printLocals;
    }

    boolean isCaptureLocals() {
        return this.captureLocals;
    }
    
    boolean isPrintLocals() {
        return this.printLocals;
    }
}
