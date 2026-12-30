
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLclampf;

public interface EXT_blend_color {

	/** Accepted by the &lt;sfactor&gt; and &lt;dfactor&gt; parameters of BlendFunc. */
	int GL_CONSTANT_COLOR_EXT = 0x8001;
	int GL_ONE_MINUS_CONSTANT_COLOR_EXT = 0x8002;
	int GL_CONSTANT_ALPHA_EXT = 0x8003;
	int GL_ONE_MINUS_CONSTANT_ALPHA_EXT = 0x8004;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev.
	*/
	int GL_BLEND_COLOR_EXT = 0x8005;

	void glBlendColorEXT(@GLclampf float red, @GLclampf float green, @GLclampf float blue, @GLclampf float alpha);

}