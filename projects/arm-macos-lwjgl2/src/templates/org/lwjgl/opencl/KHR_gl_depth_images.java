
package org.lwjgl.opencl;

import org.lwjgl.util.generator.Extension;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
@Extension(postfix = "KHR", className = "KHRGLDepthImages")
public interface KHR_gl_depth_images {

	/** cl_channel_order */
	int CL_DEPTH_STENCIL = 0x10BE;

	/** cl_channel_type */
	int CL_UNORM_INT24 = 0x10DF;

}