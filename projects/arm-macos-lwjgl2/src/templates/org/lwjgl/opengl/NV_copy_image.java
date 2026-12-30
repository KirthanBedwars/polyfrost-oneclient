
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface NV_copy_image {

	void glCopyImageSubDataNV(
			@GLuint int srcName, @GLenum int srcTarget, int srcLevel,
			int srcX, int srcY, int srcZ,
			@GLuint int dstName, @GLenum int dstTarget, int dstLevel,
			int dstX, int dstY, int dstZ,
			@GLsizei int width, @GLsizei int height, @GLsizei int depth);

	// TODO: Implement WGL and GLX cross-context copying.

}