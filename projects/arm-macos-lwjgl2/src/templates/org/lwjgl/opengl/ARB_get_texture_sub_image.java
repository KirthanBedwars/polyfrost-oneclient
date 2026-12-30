
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface ARB_get_texture_sub_image {

	@Reuse("GL45")
	void glGetTextureSubImage(
		@GLuint int texture, int level, int xoffset, int yoffset, int zoffset,
		@GLsizei int width, @GLsizei int height, @GLsizei int depth,
		@GLenum int format, @GLenum int type,
		@AutoSize("pixels") @GLsizei int bufSize,
		@OutParameter
		@BufferObject(BufferKind.PackPBO)
		@GLbyte
		@GLshort
		@GLint
		@GLfloat
		@GLdouble Buffer pixels
	);

	@Reuse("GL45")
	void glGetCompressedTextureSubImage(
		@GLuint int texture, int level, int xoffset, int yoffset, int zoffset,
		@GLsizei int width, @GLsizei int height, @GLsizei int depth,
		@AutoSize("pixels") @GLsizei int bufSize,
		@OutParameter
		@BufferObject(BufferKind.PackPBO)
		@GLbyte
		@GLshort
		@GLint
		@GLfloat
		@GLdouble Buffer pixels
	);

}