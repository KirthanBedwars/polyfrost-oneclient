
package org.lwjgl.util.generator.opengl;

/**
 *
 * @version $Revision: 3279 $
 */

import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import javax.lang.model.type.TypeKind;

@NativeType
@Target({ ElementType.PARAMETER, ElementType.METHOD })
public @interface GLvoid {
	TypeKind value() default TypeKind.BYTE;
}
