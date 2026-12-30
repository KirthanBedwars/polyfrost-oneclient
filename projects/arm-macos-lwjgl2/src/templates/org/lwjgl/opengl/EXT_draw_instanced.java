
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface EXT_draw_instanced {

	void glDrawArraysInstancedEXT(@GLenum int mode, int first, @GLsizei int count, @GLsizei int primcount);

	void glDrawElementsInstancedEXT(@GLenum int mode, @AutoSize("indices") @GLsizei int count, @AutoType("indices") @GLenum int type,
						@BufferObject(BufferKind.ElementVBO)
						@Const
						@GLubyte
						@GLushort
						@GLuint Buffer indices, @GLsizei int primcount);

}