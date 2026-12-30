
package org.lwjgl.opencl;

import org.lwjgl.PointerBuffer;
import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;
import org.lwjgl.util.generator.opencl.cl_int;
import org.lwjgl.util.generator.opencl.cl_void;
import org.lwjgl.util.generator.opencl.size_t;

import java.nio.ByteBuffer;

@CLDeviceExtension
public interface KHR_subgroups {

	@cl_int
	int clGetKernelSubGroupInfoKHR(@PointerWrapper("cl_kernel") CLKernel kernel,
	                               @PointerWrapper(value = "cl_device_id", canBeNull = true) CLDevice device,
	                               @NativeType("cl_kernel_sub_group_info") int param_name,
	                               @AutoSize(value = "input_value", canBeNull = true) @size_t long input_value_size,
	                               @Check(canBeNull = true) @Const @cl_void ByteBuffer input_value,
	                               @AutoSize(value = "param_value", canBeNull = true) @size_t long param_value_size,
	                               @OutParameter @Check(canBeNull = true) @cl_void ByteBuffer param_value,
	                               @OutParameter @Check(value = "1", canBeNull = true) @NativeType("size_t") PointerBuffer param_value_size_ret);

}