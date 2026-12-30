
package org.lwjgl.opencl;

import org.lwjgl.PointerBuffer;
import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opencl.*;

import java.nio.ByteBuffer;

@CLPlatformExtension
@CLDeviceExtension
@Extension(postfix = "KHR", className = "KHRGLSharing")
public interface KHR_gl_sharing {

	/**
	 * Returned by clCreateContext, clCreateContextFromType, and
	 * clGetGLContextInfoKHR when an invalid OpenGL context or share group
	 * object handle is specified in &lt;properties&gt;:
	 */
	int CL_INVALID_GL_SHAREGROUP_REFERENCE_KHR = -1000;

	/** Accepted as the &lt;param_name&gt; argument of clGetGLContextInfoKHR: */
	int CL_CURRENT_DEVICE_FOR_GL_CONTEXT_KHR = 0x2006,
		CL_DEVICES_FOR_GL_CONTEXT_KHR = 0x2007;

	/**
	 * Accepted as an attribute name in the 'properties' argument of
	 * clCreateContext and clCreateContextFromType:
	 */
	int CL_GL_CONTEXT_KHR = 0x2008,
		CL_EGL_DISPLAY_KHR = 0x2009,
		CL_GLX_DISPLAY_KHR = 0x200A,
		CL_WGL_HDC_KHR = 0x200B,
		CL_CGL_SHAREGROUP_KHR = 0x200C;

	@Code(
		javaBeforeNative = "\t\tif ( param_value_size_ret == null && APIUtil.isDevicesParam(param_name) ) param_value_size_ret = APIUtil.getBufferPointer();",
		javaAfterNative = "\t\tif ( __result == CL10.CL_SUCCESS && param_value != null && APIUtil.isDevicesParam(param_name) ) APIUtil.getCLPlatform(properties).registerCLDevices(param_value, param_value_size_ret);"
	)
	@cl_int
	int clGetGLContextInfoKHR(@NullTerminated @Const @NativeType("cl_context_properties") PointerBuffer properties,
	                          @NativeType("cl_gl_context_info") int param_name,
	                          @AutoSize(value = "param_value", canBeNull = true) @size_t long param_value_size,
	                          @OutParameter @Check(canBeNull = true) @cl_void ByteBuffer param_value,
	                          @OutParameter @Check(value = "1", canBeNull = true) @NativeType("size_t") PointerBuffer param_value_size_ret);

}