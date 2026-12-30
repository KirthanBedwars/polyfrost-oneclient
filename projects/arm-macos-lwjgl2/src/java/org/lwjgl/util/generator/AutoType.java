
package org.lwjgl.util.generator;

/**
 *
 * Indicates that a parameter should be pre-computed according
 * to the type of a Buffer parameter.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Auto
@Target(ElementType.PARAMETER)
public @interface AutoType {
	String value(); // The parameter to get the type from
}
