
package org.lwjgl.opencl;

import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
public interface AMD_device_memory_flags {

	/** Alloc from GPU's CPU visible heap. */
	int CL_MEM_USE_PERSISTENT_MEM_AMD = (1 << 6);

}