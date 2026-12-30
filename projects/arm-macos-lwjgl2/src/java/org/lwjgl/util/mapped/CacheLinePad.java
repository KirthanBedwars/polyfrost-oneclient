
package org.lwjgl.util.mapped;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * When this annotation is used on a field, automatic cache-line-sized padding
 * will be inserted around the field. This is useful in multi-threaded algorithms
 * to avoid cache line false sharing. The annotation defaults to padding after
 * the field, but can be changed to before or both before and after. It can be
 * applied to both mapped object fields and POJO primitive fields.
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface CacheLinePad {

	/**
	 * When true, cache-line padding will be inserted before the field.
	 *
	 * @return true if cache-line padding will be inserted before the field
	 */
	boolean before() default false;

	/**
	 * When true, cache-line padding will be inserted after the field.
	 *
	 * @return true if cache-line padding will be inserted after the field
	 */
	boolean after() default true;

}
