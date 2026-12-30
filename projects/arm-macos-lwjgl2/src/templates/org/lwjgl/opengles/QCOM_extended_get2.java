
package org.lwjgl.opengles;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.OutParameter;
import org.lwjgl.util.generator.opengl.GLchar;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface QCOM_extended_get2 {

	void glExtGetShadersQCOM(@OutParameter @Check("1") @GLuint IntBuffer shaders,
	                         @AutoSize("shaders") int maxShaders,
	                         @OutParameter @Check("1") IntBuffer numShaders);

	void glExtGetProgramsQCOM(@OutParameter @Check("1") @GLuint IntBuffer programs,
	                          @AutoSize("programs") int maxPrograms,
	                          @OutParameter @Check("1") IntBuffer numPrograms);

	boolean glExtIsProgramBinaryQCOM(@GLuint int program);

	void glExtGetProgramBinarySourceQCOM(@GLuint int program, @GLenum int shadertype,
	                                     @OutParameter @Check @GLchar ByteBuffer source, @OutParameter @Check("1") IntBuffer length);

}