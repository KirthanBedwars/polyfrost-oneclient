
package org.lwjgl.opencl;

import org.lwjgl.PointerBuffer;
import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opencl.CLDeviceExtension;
import org.lwjgl.util.generator.opencl.cl_bitfield;
import org.lwjgl.util.generator.opencl.cl_int;
import org.lwjgl.util.generator.opencl.cl_uint;

@CLDeviceExtension
public interface EXT_migrate_memobject {

	/**
	 * Besides a value of zero, the following cl_mem_migration_flags_ext values are
	 * allowed:
	 */
	int CL_MIGRATE_MEM_OBJECT_HOST_EXT = 0x1;

	/**
	 * Returned in the &lt;param_value&gt; parameter of the clGetEventInfo when
	 * &lt;param_name&gt; is CL_EVENT_COMMAND_TYPE:
	 */
	int CL_COMMAND_MIGRATE_MEM_OBJECT_EXT = 0x4040;

	@Code(javaAfterNative = "\t\tif ( __result == CL10.CL_SUCCESS ) command_queue.registerCLEvent(event);")
	@cl_int
	int clEnqueueMigrateMemObjectEXT(@PointerWrapper("cl_command_queue") CLCommandQueue command_queue,
	                                 @AutoSize("mem_objects") @cl_uint int num_mem_objects,
	                                 @Check("1") @Const @NativeType("cl_mem") PointerBuffer mem_objects,
	                                 @cl_bitfield @NativeType("cl_mem_migration_flags_ext") long flags,
	                                 @AutoSize(value = "event_wait_list", canBeNull = true) @cl_uint int num_events_in_wait_list,
	                                 @Check(canBeNull = true) @Const @NativeType("cl_event") PointerBuffer event_wait_list,
	                                 @OutParameter @Check(value = "1", canBeNull = true) @NativeType("cl_event") PointerBuffer event);

	@Alternate("clEnqueueMigrateMemObjectEXT")
	@Code(javaAfterNative = "\t\tif ( __result == CL10.CL_SUCCESS ) command_queue.registerCLEvent(event);")
	@cl_int
	int clEnqueueMigrateMemObjectEXT(@PointerWrapper("cl_command_queue") CLCommandQueue command_queue,
	                                 @Constant("1") @cl_uint int num_mem_objects,
	                                 @Constant(value = "APIUtil.getPointer(mem_object)", keepParam = true) CLMem mem_object,
	                                 @cl_bitfield @NativeType("cl_mem_migration_flags_ext") long flags,
	                                 @AutoSize(value = "event_wait_list", canBeNull = true) @cl_uint int num_events_in_wait_list,
	                                 @Check(canBeNull = true) @Const @NativeType("cl_event") PointerBuffer event_wait_list,
	                                 @OutParameter @Check(value = "1", canBeNull = true) @NativeType("cl_event") PointerBuffer event);

}