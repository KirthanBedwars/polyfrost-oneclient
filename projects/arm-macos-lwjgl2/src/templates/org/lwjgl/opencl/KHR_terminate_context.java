
package org.lwjgl.opencl;

import org.lwjgl.util.generator.PointerWrapper;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;
import org.lwjgl.util.generator.opencl.cl_int;

@CLDeviceExtension
public interface KHR_terminate_context {

	int CL_DEVICE_TERMINATE_CAPABILITY_KHR = 0x200F,
		CL_CONTEXT_TERMINATE_KHR           = 0x2010;

	@cl_int
	int clTerminateContextKHR(@PointerWrapper("cl_context") CLContext context);

}