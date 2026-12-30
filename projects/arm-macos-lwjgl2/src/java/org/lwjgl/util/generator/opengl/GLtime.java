
package org.lwjgl.util.generator.opengl;

/**
 * Unsigned binary representing an absolute absolute or relative time interval.
 * Precision is nanoseconds but accuracy is implementation-dependent.
 *
 */

import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@NativeType
@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface GLtime {
}