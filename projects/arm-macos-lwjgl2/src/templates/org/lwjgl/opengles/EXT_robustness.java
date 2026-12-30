
package org.lwjgl.opengles;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.OutParameter;
import org.lwjgl.util.generator.StripPostfix;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public interface EXT_robustness {

	/** Returned by GetGraphicsResetStatusEXT: */
	int GL_NO_ERROR                   = 0x0000,
		GL_GUILTY_CONTEXT_RESET_EXT   = 0x8253,
		GL_INNOCENT_CONTEXT_RESET_EXT = 0x8254,
		GL_UNKNOWN_CONTEXT_RESET_EXT  = 0x8255;

	/**
	 * Accepted by the &lt;value&gt; parameter of GetBooleanv, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_CONTEXT_ROBUST_ACCESS_EXT       = 0x90F3,
		GL_RESET_NOTIFICATION_STRATEGY_EXT = 0x8256;

	/**
	 * Returned by GetIntegerv and related simple queries when &lt;value&gt; is
	 * RESET_NOTIFICATION_STRATEGY_EXT :
	 */
	int GL_LOSE_CONTEXT_ON_RESET_EXT = 0x8252,
		GL_NO_RESET_NOTIFICATION_EXT = 0x8261;

	@GLenum
	int glGetGraphicsResetStatusEXT();

	void glReadnPixelsEXT(int x, int y, @GLsizei int width, @GLsizei int height,
	                      @GLenum int format, @GLenum int type, @AutoSize("data") @GLsizei int bufSize,
	                      @OutParameter @GLbyte @GLshort @GLint @GLfloat Buffer data);

	@StripPostfix("params")
	void glGetnUniformfvEXT(@GLuint int program, int location, @AutoSize("params") @GLsizei int bufSize, @OutParameter FloatBuffer params);

	@StripPostfix("params")
	void glGetnUniformivEXT(@GLuint int program, int location, @AutoSize("params") @GLsizei int bufSize, @OutParameter IntBuffer params);

}