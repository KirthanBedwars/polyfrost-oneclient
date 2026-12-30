
package org.lwjgl.opengles;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

public interface NV_fence {

	/** Accepted by the &lt;condition&gt; parameter of SetFenceNV: */
	int GL_ALL_COMPLETED_NV = 0x84F2;

	/** Accepted by the &lt;pname&gt; parameter of GetFenceivNV: */
	int GL_FENCE_STATUS_NV    = 0x84F3,
		GL_FENCE_CONDITION_NV = 0x84F4;

	void glGenFencesNV(@AutoSize("fences") @GLsizei int n, @OutParameter @GLuint IntBuffer fences);

	@Alternate("glGenFencesNV")
	@GLreturn("fences")
	void glGenFencesNV2(@Constant("1") @GLsizei int n, @OutParameter @GLuint IntBuffer fences);

	void glDeleteFencesNV(@AutoSize("fences") @GLsizei int n, @Const @GLuint IntBuffer fences);

	@Alternate("glDeleteFencesNV")
	void glDeleteFencesNV(@Constant("1") @GLsizei int n, @Const @GLuint @Constant(value = "APIUtil.getInt(fence)", keepParam = true) int fence);

	void glSetFenceNV(@GLuint int fence, @GLenum int condition);

	boolean glTestFenceNV(@GLuint int fence);

	void glFinishFenceNV(@GLuint int fence);

	boolean glIsFenceNV(@GLuint int fence);

	void glGetFenceivNV(@GLuint int fence, @GLenum int pname, @OutParameter @Check("1") IntBuffer params);

}