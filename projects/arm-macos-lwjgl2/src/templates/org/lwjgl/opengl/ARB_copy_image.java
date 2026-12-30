
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_copy_image {

	@Reuse("GL43")
	void glCopyImageSubData(
		@GLuint int srcName, @GLenum int srcTarget, int srcLevel,
		int srcX, int srcY, int srcZ,
		@GLuint int dstName, @GLenum int dstTarget, int dstLevel,
		int dstX, int dstY, int dstZ,
		@GLsizei int srcWidth, @GLsizei int srcHeight, @GLsizei int srcDepth);

}