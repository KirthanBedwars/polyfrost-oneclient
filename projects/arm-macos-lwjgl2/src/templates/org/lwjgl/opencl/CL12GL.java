
package org.lwjgl.opencl;

import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.NativeType;
import org.lwjgl.util.generator.OutParameter;
import org.lwjgl.util.generator.PointerWrapper;
import org.lwjgl.util.generator.opencl.cl_int;

import java.nio.IntBuffer;

/** The core OpenCL 1.2 OpenGL interrop functionality. */
public interface CL12GL {

	/* cl_gl_object_type */
	int CL_GL_OBJECT_TEXTURE2D_ARRAY = 0x200E,
		CL_GL_OBJECT_TEXTURE1D       = 0x200F,
		CL_GL_OBJECT_TEXTURE1D_ARRAY = 0x2010,
		CL_GL_OBJECT_TEXTURE_BUFFER  = 0x2011;

	@Check(value = "errcode_ret", canBeNull = true)
	@PointerWrapper(value = "cl_mem", params = "context")
	CLMem clCreateFromGLTexture(@PointerWrapper("cl_context") CLContext context,
	                            @NativeType("cl_mem_flags") long flags,
	                            @NativeType("GLenum") int target,
	                            @NativeType("GLint") int miplevel,
	                            @NativeType("GLuint") int texture,
	                            @OutParameter @Check(value = "1", canBeNull = true) @cl_int IntBuffer errcode_ret);

}