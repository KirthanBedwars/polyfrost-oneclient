
package org.lwjgl.util.generator;

/**
 *
 * This annotation implies that a method have its postfix stripped
 * according to a specified Buffer parameter.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.METHOD)
public @interface StripPostfix {
	String value(); // The parameter to deduce the postfix from
	String extension() default "NULL";
	boolean hasPostfix() default true;
	String postfix() default "NULL";
}
