
package org.lwjgl.opengles;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface EXT_debug_label {

	/**
	 * Accepted by the &lt;type&gt; parameter of LabelObjectEXT and
	 * GetObjectLabelEXT:
	 */
	int GL_BUFFER_OBJECT_EXT           = 0x9151,
		GL_SHADER_OBJECT_EXT           = 0x8B48,
		GL_PROGRAM_OBJECT_EXT          = 0x8B40,
		GL_VERTEX_ARRAY_OBJECT_EXT     = 0x9154,
		GL_QUERY_OBJECT_EXT            = 0x9153,
		GL_PROGRAM_PIPELINE_OBJECT_EXT = 0x8A4F;

	void glLabelObjectEXT(@GLenum int type, @GLuint int object,
	                      @AutoSize("label") @GLsizei int length,
	                      @Const @GLchar ByteBuffer label);

	@Alternate("glLabelObjectEXT")
	void glLabelObjectEXT(@GLenum int type, @GLuint int object,
	                      @Constant("label.length()") @GLsizei int length,
	                      CharSequence label);

	void glGetObjectLabelEXT(@GLenum int type, @GLuint int object,
	                         @AutoSize(value = "label", canBeNull = true) @GLsizei int bufSize,
	                         @Check(value = "1", canBeNull = true) @OutParameter @GLsizei IntBuffer length,
	                         @Check(canBeNull = true) @OutParameter @GLchar ByteBuffer label);

	@Alternate("glGetObjectLabelEXT")
	@GLreturn(value = "label", maxLength = "bufSize")
	void glGetObjectLabelEXT2(@GLenum int type, @GLuint int object,
	                          @GLsizei int bufSize,
	                          @Constant("MemoryUtil.getAddress0(label_length)") @OutParameter @GLsizei IntBuffer length,
	                          @OutParameter @GLchar ByteBuffer label);

}