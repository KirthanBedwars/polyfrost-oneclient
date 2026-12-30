
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface EXT_texture_storage {

	/** Accepted by the &lt;value&gt; parameter of GetTexParameter{if}v: */

	int GL_TEXTURE_IMMUTABLE_FORMAT_EXT = 0x912F;
	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexStorage* when
	 * implemented on OpenGL ES:
	 */
	int GL_ALPHA8_EXT                   = 0x803C,
		GL_LUMINANCE8_EXT               = 0x8040,
		GL_LUMINANCE8_ALPHA8_EXT        = 0x8045,
		GL_RGBA32F_EXT                  = 0x8814,
		GL_RGB32F_EXT                   = 0x8815,
		GL_ALPHA32F_EXT                 = 0x8816,
		GL_LUMINANCE32F_EXT             = 0x8818,
		GL_LUMINANCE_ALPHA32F_EXT       = 0x8819,
		GL_RGBA16F_EXT                  = 0x881A,
		GL_RGB16F_EXT                   = 0x881B,
		GL_ALPHA16F_EXT                 = 0x881C,
		GL_LUMINANCE16F_EXT             = 0x881E,
		GL_LUMINANCE_ALPHA16F_EXT       = 0x881F,
		GL_RGB10_A2_EXT                 = 0x8059,
		GL_RGB10_EXT                    = 0x8052,
		GL_BGRA8_EXT                    = 0x93A1;

	void glTexStorage1DEXT(@GLenum int target, @GLsizei int levels,
	                       @GLenum int internalformat,
	                       @GLsizei int width);

	void glTexStorage2DEXT(@GLenum int target, @GLsizei int levels,
	                       @GLenum int internalformat,
	                       @GLsizei int width, @GLsizei int height);

	void glTexStorage3DEXT(@GLenum int target, @GLsizei int levels,
	                       @GLenum int internalformat,
	                       @GLsizei int width, @GLsizei int height, @GLsizei int depth);

	void glTextureStorage1DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width);

	void glTextureStorage2DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width, @GLsizei int height);

	void glTextureStorage3DEXT(@GLuint int texture, @GLenum int target, @GLsizei int levels,
	                           @GLenum int internalformat,
	                           @GLsizei int width, @GLsizei int height, @GLsizei int depth);

}