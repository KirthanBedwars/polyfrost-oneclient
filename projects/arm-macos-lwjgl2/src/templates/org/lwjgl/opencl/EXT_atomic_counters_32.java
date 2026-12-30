
package org.lwjgl.opencl;

import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
public interface EXT_atomic_counters_32 {

	/** CLDevice query: Max number of atomic counters that can be used by a kernel. */
	int CL_DEVICE_MAX_ATOMIC_COUNTERS_EXT = 0x4032;

}