
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLbitfield;
import org.lwjgl.util.generator.opengl.GLenum;

public interface ANGLE_framebuffer_blit {

	/**
	 * Accepted by the &lt;target&gt; parameter of BindFramebuffer,
	 * CheckFramebufferStatus, FramebufferTexture2D, FramebufferTexture3DOES,
	 * FramebufferRenderbuffer, and
	 * GetFramebufferAttachmentParameteriv:
	 */
	int GL_READ_FRAMEBUFFER_ANGLE = 0x8CA8,
		GL_DRAW_FRAMEBUFFER_ANGLE = 0x8CA9;

	/** Accepted by the &lt;pname&gt; parameters of GetIntegerv and GetFloatv: */
	int GL_DRAW_FRAMEBUFFER_BINDING_ANGLE = 0x8CA6, // alias FRAMEBUFFER_BINDING
		GL_READ_FRAMEBUFFER_BINDING_ANGLE = 0x8CAA;

	void glBlitFramebufferANGLE(int srcX0, int srcY0, int srcX1, int srcY1,
	                            int dstX0, int dstY0, int dstX1, int dstY1,
	                            @GLbitfield int mask, @GLenum int filter);

}