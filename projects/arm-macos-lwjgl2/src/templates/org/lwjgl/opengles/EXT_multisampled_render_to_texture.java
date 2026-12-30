
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface EXT_multisampled_render_to_texture {

	/** Accepted by the &lt;pname&gt; parameter of GetRenderbufferParameteriv: */
	int GL_RENDERBUFFER_SAMPLES_EXT = 0x9133;

	/** Returned by CheckFramebufferStatus: */
	int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE_EXT = 0x9134;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_MAX_SAMPLES_EXT = 0x9135;

	/** Accepted by the &lt;pname&gt; parameter of GetFramebufferAttachmentParameteriv: */
	int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_SAMPLES_EXT = 0x8D6C;

	void glRenderbufferStorageMultisampleEXT(
		@GLenum int target, @GLsizei int samples,
		@GLenum int internalformat,
		@GLsizei int width, @GLsizei int height);

	void glFramebufferTexture2DMultisampleEXT(
		@GLenum int target, @GLenum int attachment,
		@GLenum int textarget, @GLuint int texture,
		int level, @GLsizei int samples);

}