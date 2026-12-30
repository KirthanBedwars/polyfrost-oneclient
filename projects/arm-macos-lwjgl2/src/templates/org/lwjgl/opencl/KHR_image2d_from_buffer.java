
package org.lwjgl.opencl;

import org.lwjgl.util.generator.Extension;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
@Extension(postfix = "KHR", className = "KHRImage2DFromBuffer")
public interface KHR_image2d_from_buffer {

	/** cl_device_info */
	int CL_DEVICE_IMAGE_PITCH_ALIGNMENT        = 0x104A,
		CL_DEVICE_IMAGE_BASE_ADDRESS_ALIGNMENT = 0x104B;

}