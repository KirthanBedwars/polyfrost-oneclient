
package org.lwjgl.opengles;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.IntBuffer;

public interface EXT_discard_framebuffer {

	/**
	 * Accepted in the &lt;attachments&gt; parameter of DiscardFramebufferEXT when the
	 * default framebuffer is bound to &lt;target&gt;:
	 */
	int GL_COLOR_EXT   = 0x1800,
		GL_DEPTH_EXT   = 0x1801,
		GL_STENCIL_EXT = 0x1802;

	void glDiscardFramebufferEXT(@GLenum int target, @AutoSize("attachments") @GLsizei int numAttachments, @Const @GLenum IntBuffer attachments);

}