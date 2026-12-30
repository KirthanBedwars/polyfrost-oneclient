
package org.lwjgl.util.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * Reuse can be used to annotate methods that duplicate functionality that has been already
 * defined somewhere else. For example, this can be applied to OpenGL core functionality that
 * exists as an ARB extension as well, but with the exact same entry points.
 *
 */
@Target(ElementType.METHOD)
public @interface Reuse {
	/** The extension Class that defines the method. */
	String value();
	String method() default "";
}