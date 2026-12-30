
package org.lwjgl.util.generator;

/**
 *
 * AutoSize specifies that a parameter should be pre-computed
 * according to the remaining() of a Buffer parameter.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Auto
@Target({ElementType.METHOD,ElementType.PARAMETER})
public @interface AutoSize {
	String value(); // The name of the Buffer parameter
	String expression() default ""; // This value is added after the argument
	boolean useExpression() default false; // When this is true, the expression result will be used directly.
	boolean canBeNull() default false; // When this is true and the Buffer parameter is null, 0 will be used.
	boolean isNative() default false; // When this is true, auto-sizing will be performed in native code.
}
