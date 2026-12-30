
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;

public interface EXT_blend_minmax {

	/** Accepted by the &lt;mode&gt; parameter of BlendEquationEXT: */
	int GL_FUNC_ADD_EXT = 0x8006,
		GL_MIN_EXT      = 0x8007,
		GL_MAX_EXT      = 0x8008;

	void glBlendEquationEXT(@GLenum int mode);

}