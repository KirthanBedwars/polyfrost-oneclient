
package org.lwjgl.opengles;

public interface EXT_color_buffer_half_float {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of RenderbufferStorage and
	 * RenderbufferStorageMultisampleAPPLE:
	 */
	int GL_RGBA16F_EXT = 0x881A,
		GL_RGB16F_EXT  = 0x881B,
		GL_RG16F_EXT   = 0x822F,
		GL_R16F_EXT    = 0x822D;

	/** Accepted by the &lt;pname&gt; parameter of GetFramebufferAttachmentParameteriv: */
	int GL_FRAMEBUFFER_ATTACHMENT_COMPONENT_TYPE_EXT = 0x8211;

	/** Returned in &lt;params&gt; by GetFramebufferAttachmentParameteriv: */
	int GL_UNSIGNED_NORMALIZED_EXT = 0x8C17;

}