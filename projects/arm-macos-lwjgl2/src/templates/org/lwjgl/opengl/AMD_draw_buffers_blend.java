
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface AMD_draw_buffers_blend {

	void glBlendFuncIndexedAMD(@GLuint int buf, @GLenum int src, @GLenum int dst);

	void glBlendFuncSeparateIndexedAMD(@GLuint int buf, @GLenum int srcRGB, @GLenum int dstRGB,
	                                   @GLenum int srcAlpha, @GLenum int dstAlpha);

	void glBlendEquationIndexedAMD(@GLuint int buf, @GLenum int mode);

	void glBlendEquationSeparateIndexedAMD(@GLuint int buf, @GLenum int modeRGB,
	                                       @GLenum int modeAlpha);

}