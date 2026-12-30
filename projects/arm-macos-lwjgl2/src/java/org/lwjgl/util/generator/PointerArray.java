
package org.lwjgl.util.generator;

/**
 *
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface PointerArray {
	/** Number of values in the string list (name of native-side parameter) */
	String value();
	/** List of string lengths (name of native-side parameter) */
	String lengths() default "";
}