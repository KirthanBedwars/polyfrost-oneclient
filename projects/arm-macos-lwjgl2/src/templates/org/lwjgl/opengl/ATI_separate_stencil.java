
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface ATI_separate_stencil {
	int GL_STENCIL_BACK_FUNC_ATI = 0x8800;
	int GL_STENCIL_BACK_FAIL_ATI = 0x8801;
	int GL_STENCIL_BACK_PASS_DEPTH_FAIL_ATI = 0x8802;
	int GL_STENCIL_BACK_PASS_DEPTH_PASS_ATI = 0x8803;

	void glStencilOpSeparateATI(@GLenum int face, @GLenum int sfail, @GLenum int dpfail, @GLenum int dppass);

	void glStencilFuncSeparateATI(@GLenum int frontfunc, @GLenum int backfunc, int ref, @GLuint int mask);
}
