
package org.lwjgl.opengles;

public interface OES_packed_depth_stencil {

	/**
	 * Accepted by the &lt;format&gt; parameter of TexImage2D and TexSubImage2D and by the
	 * &lt;internalformat&gt; parameter of TexImage2D:
	 */
	int GL_DEPTH_STENCIL_OES = 0x84F9;

	/** Accepted by the &lt;type&gt; parameter of TexImage2D and TexSubImage2D: */
	int GL_UNSIGNED_INT_24_8_OES = 0x84FA;

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of RenderbufferStorage, and
	 * returned in the &lt;params&gt; parameter of GetRenderbufferParameteriv when
	 * &lt;pname&gt; is RENDERBUFFER_INTERNAL_FORMAT:
	 */
	int GL_DEPTH24_STENCIL8_OES = 0x88F0;

}