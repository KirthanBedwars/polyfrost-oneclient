package org.polyfrost.interlace.runtime;

/**
 * @author xtrm
 * @since 0.1.0
 */
public class InterlacedHelper {
    public static void unimplemented() {
        StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        String string = "Unimplemented method " +
                trace[2].getClassName() + "#" + trace[2].getMethodName() +
                " called from " +
                trace[3].getClassName() + "#" + trace[3].getMethodName();
        throw new Error(string);
    }
}
