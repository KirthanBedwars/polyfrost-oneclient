
package org.lwjgl.util.generator;

/**
 * This annotation can be used for extensions that have aliases
 * with the exact same functionality.
 * <p/>
 * This is currently only implemented for context-specific functionality.
 *
 */
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
public @interface Alias {

	/** The aliased extension name. */
	String value();

	/** The function name postfix for the aliased version. (optional) */
	String postfix() default "";

}