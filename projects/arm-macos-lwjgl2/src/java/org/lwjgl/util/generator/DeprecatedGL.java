
package org.lwjgl.util.generator;

/**
 * Use this annotation on extensions with deprecated functionality.
 * Functions in such extensions marked with this annotation will not be loaded in a forward compatible context.
 *
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.METHOD })
public @interface DeprecatedGL {
}