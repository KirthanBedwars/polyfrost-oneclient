
package org.lwjgl.util.generator;

/**
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface Const {
}
