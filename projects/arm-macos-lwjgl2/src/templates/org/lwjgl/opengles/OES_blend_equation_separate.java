
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;

public interface OES_blend_equation_separate {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_BLEND_EQUATION_RGB_OES   = 0x8009,
		GL_BLEND_EQUATION_ALPHA_OES = 0x883D;

	void glBlendEquationSeparateOES(@GLenum int modeRGB, @GLenum int modeAlpha);

}