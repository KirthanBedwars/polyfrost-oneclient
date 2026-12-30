
package org.lwjgl.opengles;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLchar;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface QCOM_driver_control {

	void glGetDriverControlsQCOM(@OutParameter @Check(value = "1", canBeNull = true) IntBuffer num,
	                             @AutoSize(value = "driverControls", canBeNull = true) @GLsizei int size,
	                             @OutParameter @Check(canBeNull = true) @GLuint IntBuffer driverControls);

	void glGetDriverControlStringQCOM(@GLuint int driverControl,
	                                  @AutoSize(value = "driverControlString", canBeNull = true) @GLsizei int bufSize,
	                                  @OutParameter @Check(value = "1", canBeNull = true) @GLsizei IntBuffer length,
	                                  @OutParameter @Check(canBeNull = true) @GLchar ByteBuffer driverControlString);

	@Alternate("glGetDriverControlStringQCOM")
	@GLreturn(value = "driverControlString", maxLength = "bufSize")
	void glGetDriverControlStringQCOM2(@GLuint int driverControl,
	                                   @GLsizei int bufSize,
	                                   @OutParameter @GLsizei @Constant("MemoryUtil.getAddress0(driverControlString_length)") IntBuffer length,
	                                   @OutParameter @GLchar ByteBuffer driverControlString);

	void glEnableDriverControlQCOM(@GLuint int driverControl);

	void glDisableDriverControlQCOM(@GLuint int driverControl);

}