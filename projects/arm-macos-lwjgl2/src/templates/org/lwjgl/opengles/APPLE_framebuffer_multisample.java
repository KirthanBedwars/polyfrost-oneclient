
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;

public interface APPLE_framebuffer_multisample {

	/** Accepted by the &lt;pname&gt; parameter of GetRenderbufferParameteriv: */
	int GL_RENDERBUFFER_SAMPLES_APPLE = 0x8CAB;

	/** Returned by CheckFramebufferStatus: */
	int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE_APPLE = 0x8D56;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_MAX_SAMPLES_APPLE = 0x8D57;

	/**
	 * Accepted by the &lt;target&gt; parameter of BindFramebuffer,
	 * CheckFramebufferStatus, FramebufferTexture2D, FramebufferRenderbuffer, and
	 * GetFramebufferAttachmentParameteriv:
	 */
	int GL_READ_FRAMEBUFFER_APPLE = 0x8CA8,
		GL_DRAW_FRAMEBUFFER_APPLE    = 0x8CA9;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_DRAW_FRAMEBUFFER_BINDING_APPLE = 0x8CA6, // FRAMEBUFFER_BINDING
		GL_READ_FRAMEBUFFER_BINDING_APPLE    = 0x8CAA;

	void glRenderbufferStorageMultisampleAPPLE(
		@GLenum int target, @GLsizei int samples,
		@GLenum int internalformat,
		@GLsizei int width, @GLsizei int height);

	void glResolveMultisampleFramebufferAPPLE();

}