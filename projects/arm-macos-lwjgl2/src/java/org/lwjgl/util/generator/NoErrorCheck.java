
package org.lwjgl.util.generator;

/**
 *
 * This annotation implies that a method should not include
 * error checking even if it is enabled.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.METHOD)
public @interface NoErrorCheck {
}
