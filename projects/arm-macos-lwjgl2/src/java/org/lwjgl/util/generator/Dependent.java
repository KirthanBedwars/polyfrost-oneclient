
package org.lwjgl.util.generator;

/**
 * Use this annotation on extensions with functionality that depends on the presence of other extensions.
 * Functions in such extensions marked with this annotation will only be loaded if the specified extension is present.
 *
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.METHOD })
public @interface Dependent {
	String value() default "";
}