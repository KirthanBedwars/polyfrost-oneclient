
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_texture_buffer_object {

	/**
	 * Accepted by the &lt;target&gt; parameter of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, MapBufferRangeARB, BindTexture, UnmapBuffer,
	 * GetBufferSubData, GetBufferParameteriv, GetBufferPointerv, and TexBufferARB,
	 * and the <pname> parameter of GetBooleanv, GetDoublev, GetFloatv, and
	 * GetIntegerv:
	 */
	int GL_TEXTURE_BUFFER_ARB = 0x8C2A;

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetBooleanv, GetDoublev,
	 * GetFloatv, and GetIntegerv:
	 */
	int GL_MAX_TEXTURE_BUFFER_SIZE_ARB = 0x8C2B;
	int GL_TEXTURE_BINDING_BUFFER_ARB = 0x8C2C;
	int GL_TEXTURE_BUFFER_DATA_STORE_BINDING_ARB = 0x8C2D;
	int GL_TEXTURE_BUFFER_FORMAT_ARB = 0x8C2E;

	void glTexBufferARB(@GLenum int target, @GLenum int internalformat, @GLuint int buffer);
}