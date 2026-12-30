
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Dependent;
import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLintptr;
import org.lwjgl.util.generator.opengl.GLsizeiptr;
import org.lwjgl.util.generator.opengl.GLuint;

@Dependent
public interface ARB_texture_buffer_range {

	/** Accepted by the &lt;pname&gt; parameter of GetTexLevelParameter: */
	int GL_TEXTURE_BUFFER_OFFSET = 0x919D,
		GL_TEXTURE_BUFFER_SIZE   = 0x919E;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_TEXTURE_BUFFER_OFFSET_ALIGNMENT = 0x919F;

	@Reuse("GL43")
	void glTexBufferRange(@GLenum int target,
	                      @GLenum int internalformat,
	                      @GLuint int buffer,
	                      @GLintptr long offset,
	                      @GLsizeiptr long size);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureBufferRangeEXT(@GLuint int texture,
	                             @GLenum int target,
	                             @GLenum int internalformat,
	                             @GLuint int buffer,
	                             @GLintptr long offset,
	                             @GLsizeiptr long size);

}