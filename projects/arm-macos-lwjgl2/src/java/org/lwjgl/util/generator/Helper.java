
package org.lwjgl.util.generator;

/**
 * Method parameters marked with <code>@Helper</code> will be considered Java-API
 * parameters and will be ignored when generating native stubs/code.
 *
 */
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.PARAMETER)
public @interface Helper {
	boolean passToNative() default false;
}