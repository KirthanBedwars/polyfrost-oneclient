
package org.lwjgl.util.generator.opengl;

import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@NativeType
@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface GLuint64EXT {
}