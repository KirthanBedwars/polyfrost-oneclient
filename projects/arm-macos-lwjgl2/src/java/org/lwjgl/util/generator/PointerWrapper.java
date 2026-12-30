
package org.lwjgl.util.generator;

/**
 */
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface PointerWrapper {
	String value(); // The native pointer type.
	boolean canBeNull() default false; // Whether the pointer may be null.
	String params() default ""; // Pass these extra parameters when constructing PointerWrapper objects.
	String factory() default ""; // Use this factory method call instead of normal object construction.
}