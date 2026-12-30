
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_draw_buffers_blend {

	void glBlendEquationiARB(@GLuint int buf, @GLenum int mode);

	void glBlendEquationSeparateiARB(@GLuint int buf, @GLenum int modeRGB, @GLenum int modeAlpha);

	void glBlendFunciARB(@GLuint int buf, @GLenum int src, @GLenum int dst);

	void glBlendFuncSeparateiARB(@GLuint int buf, @GLenum int srcRGB, @GLenum int dstRGB, @GLenum int srcAlpha, @GLenum int dstAlpha);

}