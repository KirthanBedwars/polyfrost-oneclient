
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;

public interface EXT_blend_minmax {

	/** Accepted by the &lt;mode&gt; parameter of BlendEquationEXT. */
	int GL_FUNC_ADD_EXT = 0x8006;
	int GL_MIN_EXT = 0x8007;
	int GL_MAX_EXT = 0x8008;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
     * GetFloatv, and GetDoublev.
     */
	int GL_BLEND_EQUATION_EXT = 0x8009;

	void glBlendEquationEXT(@GLenum int mode);

}