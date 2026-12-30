
package org.lwjgl.util.mapped;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * This annotation can be used on fields of {@link MappedObject} subclasses,
 * to manually specify byte offsets and lengths. This is useful when the
 * mapped fields require custom alignment. {@link java.nio.ByteBuffer}
 * fields are required to have this annotation with a hardcoded byte length.
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface MappedField {

	/**
	 * Specifies the field byte offset within the mapped object.
	 *
	 * @return the field byte offset
	 */
	long byteOffset() default -1;

	/**
	 * Specifies the field byte length. Required for {@link java.nio.ByteBuffer} fields.
	 *
	 * @return the field byte length
	 */
	long byteLength() default -1;

}