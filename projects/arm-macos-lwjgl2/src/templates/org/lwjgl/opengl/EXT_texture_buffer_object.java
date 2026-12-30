
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface EXT_texture_buffer_object {

	/**
	 * Accepted by the &lt;target&gt; parameter of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, BindTexture, UnmapBuffer, GetBufferSubData,
	 * GetBufferParameteriv, GetBufferPointerv, and TexBufferEXT, and
	 * the &lt;pname&gt; parameter of GetBooleanv, GetDoublev, GetFloatv, and
	 * GetIntegerv:
	 */
	int GL_TEXTURE_BUFFER_EXT = 0x8C2A;

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetBooleanv, GetDoublev,
	 * GetFloatv, and GetIntegerv:
	 */
	int GL_MAX_TEXTURE_BUFFER_SIZE_EXT = 0x8C2B;
	int GL_TEXTURE_BINDING_BUFFER_EXT = 0x8C2C;
	int GL_TEXTURE_BUFFER_DATA_STORE_BINDING_EXT = 0x8C2D;
	int GL_TEXTURE_BUFFER_FORMAT_EXT = 0x8C2E;

	void glTexBufferEXT(@GLenum int target, @GLenum int internalformat, @GLuint int buffer);

}