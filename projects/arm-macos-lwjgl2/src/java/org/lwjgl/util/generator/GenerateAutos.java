
package org.lwjgl.util.generator;

/**
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.METHOD)
public @interface GenerateAutos {
	/** If true, a size variable will be generated. */
	String[] sizeVariables() default {};
}
