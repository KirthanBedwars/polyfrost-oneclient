
package org.lwjgl.util.generator;

/**
 *
 * This annotation indicates that another annotation is
 * a native type.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target({ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
public @interface NativeType {
	String value() default "";
}
