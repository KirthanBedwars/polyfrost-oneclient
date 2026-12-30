
package org.lwjgl.opencl;

import org.lwjgl.util.generator.opencl.CLDeviceExtension;

@CLDeviceExtension
public interface INTEL_immediate_execution {

	// TODO: Update when spec is released publicly.

	/** cl_command_queue_properties - bitfield */
    int CL_QUEUE_IMMEDIATE_EXECUTION_ENABLE_INTEL = (1 << 2);

    /** cl_device_exec_capabilities - bitfield */
    int CL_EXEC_IMMEDIATE_EXECUTION_INTEL = (1 << 2);

}