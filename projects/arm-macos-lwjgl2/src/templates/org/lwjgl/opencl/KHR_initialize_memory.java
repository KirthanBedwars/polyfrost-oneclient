
package org.lwjgl.opencl;

import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
public interface KHR_initialize_memory {

	/** cl_context_properties */
	int CL_CONTEXT_MEMORY_INITIALIZE_KHR = 0x200E;

	/** */
	int CL_CONTEXT_MEMORY_INITIALIZE_LOCAL_KHR    = 0x1, // TODO: Find value
		CL_CONTEXT_MEMORY_INITIALIZE_PRIVATE_KHR = 0x2; // TODO: Find value

}