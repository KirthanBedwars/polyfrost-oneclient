
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface ARB_clear_texture {

	/**
	 * Accepted by the &lt;pname&gt; parameter for GetInternalformativ and
	 * GetInternalformati64v:
	 */
	int GL_CLEAR_TEXTURE = 0x9365;

	@Reuse("GL44")
	void glClearTexImage(@GLuint int texture, int level,
	                     @GLenum int format, @GLenum int type,
	                     @Check(value = "1", canBeNull = true)
	                     @Const
	                     @GLbyte
	                     @GLshort
	                     @GLint
	                     @GLuint64
	                     @GLfloat
	                     @GLdouble Buffer data);

	@Reuse("GL44")
	void glClearTexSubImage(@GLuint int texture, int level,
	                        int xoffset, int yoffset, int zoffset,
	                        @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                        @GLenum int format, @GLenum int type,
	                        @Check(value = "1", canBeNull = true)
	                        @Const
	                        @GLbyte
	                        @GLshort
	                        @GLint
	                        @GLuint64
	                        @GLfloat
	                        @GLdouble Buffer data);

}