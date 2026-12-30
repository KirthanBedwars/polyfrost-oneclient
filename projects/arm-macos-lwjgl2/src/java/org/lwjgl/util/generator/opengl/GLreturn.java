
package org.lwjgl.util.generator.opengl;

/**
 * When a method is annonated with @GLreturn, the specified output Buffer parameter
 * will be used to return a single value. The primitive type will match the Buffer type.
 * String will be returned if the Buffer is a ByteBuffer annotated with @GLchar.
 *
 */
import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@NativeType
@Target({ ElementType.METHOD })
public @interface GLreturn {
	/** The Buffer parameter to use as the method result. */
	String value();
	/** The argument that specifies the maximum number of bytes that may be read (String results only). */
	String maxLength() default "";
	/** If true, the maxLength value is going to be used when creating the String. */
	boolean forceMaxLength() default false;
	///** If we use the byte buffer for another parameter, an offset must be used. */
	//String offset() default "";
}