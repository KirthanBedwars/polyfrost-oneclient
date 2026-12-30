
package org.lwjgl.util.generator.opencl;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/** Extension templates marked with @CLPlatformExtension will be considered CL platform extensions. */
@Target(ElementType.TYPE)
public @interface CLPlatformExtension {

}