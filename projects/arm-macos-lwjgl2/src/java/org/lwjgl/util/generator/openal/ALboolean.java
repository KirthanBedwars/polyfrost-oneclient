
package org.lwjgl.util.generator.openal;

/**
 *
 * @version $Revision: 2983 $
 */

import org.lwjgl.util.generator.NativeType;

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@NativeType
@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface ALboolean {
}
