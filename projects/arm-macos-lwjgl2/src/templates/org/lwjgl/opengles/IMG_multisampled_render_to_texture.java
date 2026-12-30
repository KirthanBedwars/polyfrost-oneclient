
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface IMG_multisampled_render_to_texture {

	/** Accepted by the &lt;pname&gt; parameter of GetRenderbufferParameteriv: */
	int GL_RENDERBUFFER_SAMPLES_IMG = 0x9133;

	/** Returned by CheckFramebufferStatus: */
	int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE_IMG = 0x9134;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev:
	 */
	int GL_MAX_SAMPLES_IMG = 0x9135;

	/** Accepted by the &lt;pname&gt; parameter of GetFramebufferAttachmentParameteriv: */
	int GL_TEXTURE_SAMPLES_IMG = 0x9136;

	void glRenderbufferStorageMultisampleIMG(
		@GLenum int target, @GLsizei int samples,
		@GLenum int internalformat,
		@GLsizei int width, @GLsizei int height);

	void glFramebufferTexture2DMultisampleIMG(
		@GLenum int target, @GLenum int attachment,
		@GLenum int textarget, @GLuint int texture,
		int level, @GLsizei int samples);

}