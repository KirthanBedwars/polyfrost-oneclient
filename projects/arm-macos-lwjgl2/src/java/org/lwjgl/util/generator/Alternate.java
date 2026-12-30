
package org.lwjgl.util.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * When a method is annonated with @Alternate, no native stub will be created and the Java method will be renamed to value().
 * This can be useful when we want to provide an alternate GL call with different arguments (created by different annotations)
 *
 */
@Target({ ElementType.METHOD })
public @interface Alternate {

	/** This must match an existing GL method name. */
	String value();

	/** If true, an alternate Java->native call will be created. Useful when the alternate implementation uses different types. */
	boolean nativeAlt() default false;

	/** Applicable when nativeAlt is true. If true, no extra native call will be generated. Useful when there's another nativeAlt already defined. */
	boolean skipNative() default false;

	/** If true, the alternate method's name will be used for the Java call. */
	boolean javaAlt() default false;
}