
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface ARB_draw_instanced {

	void glDrawArraysInstancedARB(@GLenum int mode, int first, @GLsizei int count, @GLsizei int primcount);

	void glDrawElementsInstancedARB(@GLenum int mode, @AutoSize("indices") @GLsizei int count, @AutoType("indices") @GLenum int type,
	                                @BufferObject(BufferKind.ElementVBO)
	                                @Const
	                                @GLubyte
	                                @GLushort
	                                @GLuint Buffer indices, @GLsizei int primcount);

}