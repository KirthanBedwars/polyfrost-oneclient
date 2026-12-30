
package org.lwjgl.util.generator.opencl;

import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import javax.lang.model.type.TypeKind;

@NativeType
@Target({ ElementType.PARAMETER, ElementType.METHOD })
public @interface cl_void {
	TypeKind value() default TypeKind.BYTE;
}