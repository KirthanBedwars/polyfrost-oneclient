
package org.lwjgl.util.generator;

/**
 * A function annotated with @Optional will allow the extension to be available even if the driver does not expose that function.
 * This is useful when certain buggy drivers miss some functionality.
 *
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
public @interface Optional {
	String reason(); // No default value to force documentation
}