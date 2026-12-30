
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;

public interface EXT_blend_func_separate {
	int GL_BLEND_DST_RGB_EXT = 0x80C8;
	int GL_BLEND_SRC_RGB_EXT = 0x80C9;
	int GL_BLEND_DST_ALPHA_EXT = 0x80CA;
	int GL_BLEND_SRC_ALPHA_EXT = 0x80CB;

	void glBlendFuncSeparateEXT(@GLenum int sfactorRGB, @GLenum int dfactorRGB, @GLenum int sfactorAlpha, @GLenum int dfactorAlpha);
}
