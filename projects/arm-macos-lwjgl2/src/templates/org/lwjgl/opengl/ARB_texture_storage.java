
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Alias;
import org.lwjgl.util.generator.Dependent;
import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

@Dependent
@Alias(value = "EXT_texture_storage", postfix = "EXT")
public interface ARB_texture_storage {

	/** Accepted by the &lt;value&gt; parameter of GetTexParameter{if}v: */
	int GL_TEXTURE_IMMUTABLE_FORMAT = 0x912F;

	@Reuse("GL42")
	void glTexStorage1D(@GLenum int target, @GLsizei int levels,
	                    @GLenum int internalformat,
	                    @GLsizei int width);

	@Reuse("GL42")
	void glTexStorage2D(@GLenum int target, @GLsizei int levels,
	                    @GLenum int internalformat,
	                    @GLsizei int width, @GLsizei int height);

	@Reuse("GL42")
	void glTexStorage3D(@GLenum int target, @GLsizei int levels,
	                    @GLenum int internalformat,
	                    @GLsizei int width, @GLsizei int height, @GLsizei int depth);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureStorage1DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureStorage2DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width, @GLsizei int height);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureStorage3DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width, @GLsizei int height, @GLsizei int depth);

}