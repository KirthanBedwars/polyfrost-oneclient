
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;

public interface ANGLE_framebuffer_multisample {

	/** Accepted by the &lt;pname&gt; parameter of GetRenderbufferParameteriv: */
	int GL_RENDERBUFFER_SAMPLES_ANGLE = 0x8CAB;

	/** Returned by CheckFramebufferStatus: */
	int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE_ANGLE = 0x8D56;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_MAX_SAMPLES_ANGLE = 0x8D57;

	void glRenderbufferStorageMultisampleANGLE(
		@GLenum int target, @GLsizei int samples,
		@GLenum int internalformat,
		@GLsizei int width, @GLsizei int height);
}