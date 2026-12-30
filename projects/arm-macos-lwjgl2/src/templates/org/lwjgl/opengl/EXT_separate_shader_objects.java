
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLchar;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.ByteBuffer;

public interface EXT_separate_shader_objects {

	/** Accepted by &lt;type&gt; parameter to GetIntegerv and GetFloatv: */
	int GL_ACTIVE_PROGRAM_EXT = 0x8B8D;

	void glUseShaderProgramEXT(@GLenum int type, @GLuint int program);

	void glActiveProgramEXT(@GLuint int program);

	@GLuint int glCreateShaderProgramEXT(@GLenum int type, @NullTerminated @Const @GLchar ByteBuffer string);

	@Alternate("glCreateShaderProgramEXT")
	@GLuint
	int glCreateShaderProgramEXT(@GLenum int type, @NullTerminated CharSequence string);

}