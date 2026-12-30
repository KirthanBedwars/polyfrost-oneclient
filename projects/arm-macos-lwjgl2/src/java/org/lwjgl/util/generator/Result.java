
package org.lwjgl.util.generator;

/**
 *
 * This annotation indicates that the method result is in the
 * specified parameter.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface Result {
}
