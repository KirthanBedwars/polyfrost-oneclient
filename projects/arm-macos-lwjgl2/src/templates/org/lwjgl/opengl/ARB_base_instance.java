
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface ARB_base_instance {

	@Reuse("GL42")
	void glDrawArraysInstancedBaseInstance(@GLenum int mode,
	                                       int first,
	                                       @GLsizei int count,
	                                       @GLsizei int primcount,
	                                       @GLuint int baseinstance);

	@Reuse("GL42")
	void glDrawElementsInstancedBaseInstance(@GLenum int mode,
	                                         @AutoSize("indices") @GLsizei int count,
	                                         @AutoType("indices") @GLenum int type,
	                                         @Const
	                                         @BufferObject(BufferKind.ElementVBO)
	                                         @GLubyte
	                                         @GLushort
	                                         @GLuint Buffer indices,
	                                         @GLsizei int primcount,
	                                         @GLuint int baseinstance);

	@Reuse("GL42")
	void glDrawElementsInstancedBaseVertexBaseInstance(@GLenum int mode,
	                                                   @AutoSize("indices") @GLsizei int count,
	                                                   @AutoType("indices") @GLenum int type,
	                                                   @Const
	                                                   @BufferObject(BufferKind.ElementVBO)
	                                                   @GLubyte
	                                                   @GLushort
	                                                   @GLuint Buffer indices,
	                                                   @GLsizei int primcount,
	                                                   int basevertex,
	                                                   @GLuint int baseinstance);

}