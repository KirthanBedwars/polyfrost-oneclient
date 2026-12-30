
package org.lwjgl.opencl;

import org.lwjgl.opengl.GLSync;
import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;
import org.lwjgl.util.generator.opencl.CLPlatformExtension;
import org.lwjgl.util.generator.opencl.cl_int;

import java.nio.IntBuffer;

@Imports("org.lwjgl.opengl.GLSync")
@CLPlatformExtension
@CLDeviceExtension
@Extension(postfix = "KHR", className = "KHRGLEvent")
public interface KHR_gl_event {

	/** Returned by clGetEventInfo when param_name is CL_EVENT_COMMAND_TYPE: */
	int CL_COMMAND_GL_FENCE_SYNC_OBJECT_KHR = 0x200D;

	@Check(value = "errcode_ret", canBeNull = true)
	@PointerWrapper(value = "cl_event", params = "context")
	CLEvent clCreateEventFromGLsyncKHR(@PointerWrapper("cl_context") CLContext context,
	                                   @PointerWrapper("cl_GLsync") GLSync sync,
	                                   @OutParameter @Check(value = "1", canBeNull = true) @cl_int IntBuffer errcode_ret);
}