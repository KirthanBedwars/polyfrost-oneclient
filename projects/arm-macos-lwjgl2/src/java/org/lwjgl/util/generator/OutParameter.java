
package org.lwjgl.util.generator;

/**
 * This annotation indicates that a parameter is written,
 * not read.
 * 
 * @version $Revision: 2286 $
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface OutParameter {
}
