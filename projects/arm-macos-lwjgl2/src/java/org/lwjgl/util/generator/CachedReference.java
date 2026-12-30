
package org.lwjgl.util.generator;

/**
 *
 * This annotation indicates that a buffer parameter is cached by
 * OpenGL.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface CachedReference {
    /** If set then this will be used as array index for accessing the stored reference. */
    String index() default "";

    /** If set then this name will be used for the reference and the reference field will not be auto generated in References. */
    String name() default "";
}
