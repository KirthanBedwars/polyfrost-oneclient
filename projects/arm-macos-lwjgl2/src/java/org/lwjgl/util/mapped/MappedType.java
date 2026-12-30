
package org.lwjgl.util.mapped;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * This annotation marks a class as a mapped object, which will go under bytecode
 * transformation at runtime. Mapped objects cannot be instantiated directly; a data
 * buffer must be mapped first and the mapped object instance will then be used as a
 * view on top of the buffer. Instead of a separate instance per "element" in the buffer,
 * only a single instance is used to manage everything. See {@link MappedObject}
 * for API details and {@link org.lwjgl.test.mapped.TestMappedObject} for examples.
 * <p/>
 * The instance fields of the annotated class should only be limited to primitive types or
 * {@link java.nio.ByteBuffer}. Static fields are supported and they can have any type.
 * <p/>
 * The purpose of mapped objects is to reduce the memory requirements required for the type
 * of data that are often used in OpenGL/OpenCL programming, while at the same time enabling
 * clean Java code. There are also performance benefits related to not having to copy data
 * between buffers and Java objects and the removal of bounds checking when accessing
 * buffer data.
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MappedType {

	/**
	 * The number of bytes to add to the total byte size.
	 * SIZEOF will be calculated as <code>SIZEOF = max(field_offset + field_length) + padding</code>.
	 * <p/>
	 * Cannot be used with {@link #cacheLinePadding()}.
	 *
	 * @return the padding amount
	 */
	int padding() default 0;

	/**
	 * When true, SIZEOF will be increased (if necessary) so that it's a multiple of the CPU cache line size.
	 * Additionally, {@link MappedObject#malloc(int)} on the mapped object type will automatically use
	 * {@link CacheUtil#createByteBuffer(int)} instead of the unaligned {@link org.lwjgl.BufferUtils#createByteBuffer(int)}.
	 * <p/>
	 * Cannot be used with {@link #padding()}.
	 *
	 * @return if cache-line padding should be applied
	 *
	 * @see CacheUtil
	 */
	boolean cacheLinePadding() default false;

	/**
	 * The mapped data memory alignment, in bytes.
	 *
	 * @return the memory alignment
	 */
	int align() default 4;

	/**
	 * When autoGenerateOffsets is true, byte offsets of the mapped fields will
	 * be generated automatically. This is convenient for packed data. For manually
	 * aligned data, autoGenerateOffsets must be set to false and the user needs
	 * to manually specify byte offsets using the {@link MappedField} annotation.
	 *
	 * @return true if automatic byte offset generation is required.
	 */
	boolean autoGenerateOffsets() default true;

}