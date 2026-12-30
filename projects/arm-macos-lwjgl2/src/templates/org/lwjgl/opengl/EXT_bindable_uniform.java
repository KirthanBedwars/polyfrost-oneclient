
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLintptr;
import org.lwjgl.util.generator.opengl.GLuint;

public interface EXT_bindable_uniform {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_MAX_VERTEX_BINDABLE_UNIFORMS_EXT = 0x8DE2;
	int GL_MAX_FRAGMENT_BINDABLE_UNIFORMS_EXT = 0x8DE3;
	int GL_MAX_GEOMETRY_BINDABLE_UNIFORMS_EXT = 0x8DE4;
	int GL_MAX_BINDABLE_UNIFORM_SIZE_EXT = 0x8DED;
	int GL_UNIFORM_BUFFER_BINDING_EXT = 0x8DEF;

	/**
	 * Accepted by the &lt;target&gt; parameters of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, UnmapBuffer, GetBufferSubData, and
	 * GetBufferPointerv:
	 */
	int GL_UNIFORM_BUFFER_EXT = 0x8DEE;

	void glUniformBufferEXT(@GLuint int program, int location, @GLuint int buffer);

	int glGetUniformBufferSizeEXT(@GLuint int program, int location);

	@GLintptr
	long glGetUniformOffsetEXT(@GLuint int program, int location);

}