
package org.lwjgl.util.generator;

/**
 *
 * Implies that a parameter is indirect, and forces the native
 * stub to use the indirection operator '&' on it.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface Indirect {
}
