
package org.lwjgl.util.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * This annotation can be used when an extension template needs
 * extra imports in its generated class.
 *
 */
@Target(ElementType.TYPE)
public @interface Imports {
	String[] value();
}