
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_texture_view {

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetTexParameterfv and
	 * GetTexParameteriv:
	 */
	int GL_TEXTURE_VIEW_MIN_LEVEL   = 0x82DB,
		GL_TEXTURE_VIEW_NUM_LEVELS  = 0x82DC,
		GL_TEXTURE_VIEW_MIN_LAYER   = 0x82DD,
		GL_TEXTURE_VIEW_NUM_LAYERS  = 0x82DE,
		GL_TEXTURE_IMMUTABLE_LEVELS = 0x82DF;

	@Reuse("GL43")
	void glTextureView(@GLuint int texture, @GLenum int target, @GLuint int origtexture,
	                   @GLenum int internalformat,
	                   @GLuint int minlevel, @GLuint int numlevels,
	                   @GLuint int minlayer, @GLuint int numlayers);

}