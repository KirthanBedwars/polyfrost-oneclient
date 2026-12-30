
package org.lwjgl.opencl;

import org.lwjgl.util.generator.Extension;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
@Extension(postfix = "KHR", className = "KHRGLMsaaSharing")
public interface KHR_gl_msaa_sharing {

	/** cl_gl_texture_info */
	int CL_GL_NUM_SAMPLES = 0x2012;

}