
package org.lwjgl.util.generator;

/**
 *
 * This annotation implies that a Buffer argument should be
 * checked for a trailing '\0'
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface NullTerminated {
	String value() default "";
}
