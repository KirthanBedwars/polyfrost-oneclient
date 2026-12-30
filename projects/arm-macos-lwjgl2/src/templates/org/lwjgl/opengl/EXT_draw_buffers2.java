
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLboolean;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;
import java.nio.ByteBuffer;

public interface EXT_draw_buffers2 {

	void glColorMaskIndexedEXT(@GLuint int buf, boolean r, boolean g, boolean b, boolean a);

	@StripPostfix("data")
	void glGetBooleanIndexedvEXT(@GLenum int value, @GLuint int index, @OutParameter @Check("4") @GLboolean ByteBuffer data);

	@Alternate("glGetBooleanIndexedvEXT")
	@GLreturn("data")
	@StripPostfix("data")
	void glGetBooleanIndexedvEXT2(@GLenum int value, @GLuint int index, @OutParameter @GLboolean ByteBuffer data);

	@StripPostfix("data")
	void glGetIntegerIndexedvEXT(@GLenum int value, @GLuint int index, @OutParameter @Check("4") IntBuffer data);

	@Alternate("glGetIntegerIndexedvEXT")
	@GLreturn("data")
	@StripPostfix("data")
	void glGetIntegerIndexedvEXT2(@GLenum int value, @GLuint int index, @OutParameter IntBuffer data);

    void glEnableIndexedEXT(@GLenum int target, @GLuint int index);

    void glDisableIndexedEXT(@GLenum int target, @GLuint int index);

    boolean glIsEnabledIndexedEXT(@GLenum int target, @GLuint int index);

}
