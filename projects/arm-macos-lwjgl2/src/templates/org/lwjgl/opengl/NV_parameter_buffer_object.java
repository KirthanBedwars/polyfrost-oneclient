
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public interface NV_parameter_buffer_object {

	/** Accepted by the &lt;pname&gt; parameter of GetProgramivARB: */
	int GL_MAX_PROGRAM_PARAMETER_BUFFER_BINDINGS_NV = 0x8DA0;
	int GL_MAX_PROGRAM_PARAMETER_BUFFER_SIZE_NV = 0x8DA1;

	/**
	 * Accepted by the &lt;target&gt; parameter of ProgramBufferParametersfvNV,
	 * ProgramBufferParametersIivNV, and ProgramBufferParametersIuivNV,
	 * BindBufferRangeNV, BindBufferOffsetNV, BindBufferBaseNV, and BindBuffer
	 * and the &lt;value&gt; parameter of GetIntegerIndexedvEXT:
	 */
	int GL_VERTEX_PROGRAM_PARAMETER_BUFFER_NV = 0x8DA2;
	int GL_GEOMETRY_PROGRAM_PARAMETER_BUFFER_NV = 0x8DA3;
	int GL_FRAGMENT_PROGRAM_PARAMETER_BUFFER_NV = 0x8DA4;

	@StripPostfix("params")
	void glProgramBufferParametersfvNV(@GLenum int target, @GLuint int buffer, @GLuint int index,
									   @AutoSize(value = "params", expression = " >> 2") @GLsizei int count, @Const FloatBuffer params);

	@StripPostfix("params")
	void glProgramBufferParametersIivNV(@GLenum int target, @GLuint int buffer, @GLuint int index,
										@AutoSize(value = "params", expression = " >> 2") @GLsizei int count, @Const IntBuffer params);

	@StripPostfix("params")
	void glProgramBufferParametersIuivNV(@GLenum int target, @GLuint int buffer, @GLuint int index,
										 @AutoSize(value = "params", expression = " >> 2") @GLuint int count, @Const @GLuint IntBuffer params);

}