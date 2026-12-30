
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;

public interface OES_blend_func_separate {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_BLEND_DST_RGB_OES = 0x80C8,
		BLEND_SRC_RGB_OES    = 0x80C9,
		BLEND_DST_ALPHA_OES  = 0x80CA,
		BLEND_SRC_ALPHA_OES  = 0x80CB;

	void glBlendFuncSeparateOES(@GLenum int sfactorRGB,
	                            @GLenum int dfactorRGB,
	                            @GLenum int sfactorAlpha,
	                            @GLenum int dfactorAlpha);

}