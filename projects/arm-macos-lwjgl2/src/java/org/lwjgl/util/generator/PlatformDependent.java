
package org.lwjgl.util.generator;

/**
 *
 * This annotation implies that the corresponding native 
 * function symbol is named after the platform specific
 * window system (glX, wgl, ...)
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.METHOD)
public @interface PlatformDependent {
	Platform[] value();
}
