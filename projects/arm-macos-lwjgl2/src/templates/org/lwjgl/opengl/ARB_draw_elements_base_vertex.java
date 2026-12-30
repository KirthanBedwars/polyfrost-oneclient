
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface ARB_draw_elements_base_vertex {

	@Reuse("GL32")
	void glDrawElementsBaseVertex(@GLenum int mode, @AutoSize("indices") @GLsizei int count, @AutoType("indices") @GLenum int type,
	                              @BufferObject(BufferKind.ElementVBO)
	                              @Const
	                              @GLubyte
	                              @GLushort
	                              @GLuint Buffer indices, int basevertex);

	@Reuse("GL32")
	void glDrawRangeElementsBaseVertex(@GLenum int mode, @GLuint int start, @GLuint int end, @AutoSize("indices") @GLsizei int count, @AutoType("indices") @GLenum int type,
	                                   @BufferObject(BufferKind.ElementVBO)
	                                   @Const
	                                   @GLubyte
	                                   @GLushort
	                                   @GLuint Buffer indices, int basevertex);

	@Reuse("GL32")
	void glDrawElementsInstancedBaseVertex(@GLenum int mode, @AutoSize("indices") @GLsizei int count, @AutoType("indices") @GLenum int type,
	                                       @BufferObject(BufferKind.ElementVBO)
	                                       @Const
	                                       @GLubyte
	                                       @GLushort
	                                       @GLuint Buffer indices, @GLsizei int primcount, int basevertex);

	//void glMultiDrawElementsBaseVertex(@GLenum int mode, @GLsizei*count, @GLenum int type, void**indices, @GLsizei int primcount, int*basevertex)

}