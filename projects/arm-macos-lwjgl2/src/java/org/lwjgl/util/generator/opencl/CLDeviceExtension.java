
package org.lwjgl.util.generator.opencl;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/** Extension templates marked with @CLDeviceExtension will be considered CL device extensions. */
@Target(ElementType.TYPE)
public @interface CLDeviceExtension {

}