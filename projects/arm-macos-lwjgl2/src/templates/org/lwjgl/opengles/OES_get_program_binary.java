
package org.lwjgl.opengles;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.OutParameter;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;
import org.lwjgl.util.generator.opengl.GLvoid;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface OES_get_program_binary {

	/** Accepted by the &lt;pname&gt; parameter of GetProgramiv: */
	int GL_PROGRAM_BINARY_LENGTH_OES = 0x8741;

	/**
	 * Accepted by the &lt;pname&lt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_NUM_PROGRAM_BINARY_FORMATS_OES = 0x87FE,
		GL_PROGRAM_BINARY_FORMATS_OES     = 0x87FF;

	void glGetProgramBinaryOES(@GLuint int program, @AutoSize("binary") @GLsizei int bufSize,
	                           @OutParameter @Check(value = "1", canBeNull = true) @GLsizei IntBuffer length,
	                           @OutParameter @Check("1") @GLenum IntBuffer binaryFormat,
	                           @OutParameter @GLvoid ByteBuffer binary);

	void glProgramBinaryOES(@GLuint int program, @GLenum int binaryFormat, @Const @GLvoid ByteBuffer binary, @AutoSize("binary") int length);

}