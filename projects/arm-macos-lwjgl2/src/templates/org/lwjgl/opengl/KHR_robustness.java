
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

@Extension(postfix = "")
public interface KHR_robustness {

	/** Returned by GetGraphicsResetStatus: */
	int GL_GUILTY_CONTEXT_RESET   = 0x8253,
		GL_INNOCENT_CONTEXT_RESET = 0x8254,
		GL_UNKNOWN_CONTEXT_RESET  = 0x8255;

	/**
	 * Accepted by the &lt;value&gt; parameter of GetBooleanv, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_CONTEXT_ROBUST_ACCESS       = 0x90F3,
		GL_RESET_NOTIFICATION_STRATEGY = 0x8256;

	/**
	 * Returned by GetIntegerv and related simple queries when &lt;value&gt; is
	 * RESET_NOTIFICATION_STRATEGY:
	 */
	int GL_LOSE_CONTEXT_ON_RESET = 0x8252,
		GL_NO_RESET_NOTIFICATION = 0x8261;

	/** Returned by GetError: */
	int GL_CONTEXT_LOST = 0x0507;

	@Reuse("GL45")
	@GLenum
	int glGetGraphicsResetStatus();

	@Reuse("GL45")
	void glReadnPixels(int x, int y, @GLsizei int width, @GLsizei int height, @GLenum int format, @GLenum int type, @AutoSize("pixels") @GLsizei int bufSize,
		@OutParameter
		@BufferObject(BufferKind.PackPBO)
		@GLbyte
		@GLshort
		@GLint
		@GLfloat
		@GLdouble Buffer pixels);

	@StripPostfix("params")
	@Reuse("GL45")
	void glGetnUniformfv(@GLuint int program, int location, @AutoSize("params") @GLsizei int bufSize, @OutParameter FloatBuffer params);

	@StripPostfix("params")
	@Reuse("GL45")
	void glGetnUniformiv(@GLuint int program, int location, @AutoSize("params") @GLsizei int bufSize, @OutParameter IntBuffer params);

	@StripPostfix("params")
	@Reuse("GL45")
	void glGetnUniformuiv(@GLuint int program, int location, @AutoSize("params") @GLsizei int bufSize, @OutParameter @GLuint IntBuffer params);

}