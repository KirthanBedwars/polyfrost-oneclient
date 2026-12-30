
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;

public interface OES_blend_subtract {

	/** Accepted by the &lt;mode&gt; parameter of BlendEquationOES: */
	int GL_FUNC_ADD_OES              = 0x8006,
		GL_FUNC_SUBTRACT_OES         = 0x800A,
		GL_FUNC_REVERSE_SUBTRACT_OES = 0x800B;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_BLEND_EQUATION_OES = 0x8009;

	void glBlendEquationOES(@GLenum int mode);

}