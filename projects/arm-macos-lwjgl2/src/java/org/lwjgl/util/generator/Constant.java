
package org.lwjgl.util.generator;

/**
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface Constant {
	String value();
	/** If true, the original parameter will not be removed from the method. */
	boolean keepParam() default false;
	/** If true, this is a native code constant. */
	boolean isNative() default false;
}
