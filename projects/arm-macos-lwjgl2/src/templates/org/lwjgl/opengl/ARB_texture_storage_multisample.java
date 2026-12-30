
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Dependent;
import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

@Dependent
public interface ARB_texture_storage_multisample {

	@Reuse("GL43")
	void glTexStorage2DMultisample(@GLenum int target,
	                               @GLsizei int samples,
	                               @GLenum int internalformat,
	                               @GLsizei int width,
	                               @GLsizei int height,
	                               boolean fixedsamplelocations);

	@Reuse("GL43")
	void glTexStorage3DMultisample(@GLenum int target,
	                               @GLsizei int samples,
	                               @GLenum int internalformat,
	                               @GLsizei int width,
	                               @GLsizei int height,
	                               @GLsizei int depth,
	                               boolean fixedsamplelocations);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureStorage2DMultisampleEXT(@GLuint int texture,
	                                      @GLenum int target,
	                                      @GLsizei int samples,
	                                      @GLenum int internalformat,
	                                      @GLsizei int width,
	                                      @GLsizei int height,
	                                      boolean fixedsamplelocations);

	@Dependent("GL_EXT_direct_state_access")
	void glTextureStorage3DMultisampleEXT(@GLuint int texture,
	                                      @GLenum int target,
	                                      @GLsizei int samples,
	                                      @GLenum int internalformat,
	                                      @GLsizei int width,
	                                      @GLsizei int height,
	                                      @GLsizei int depth,
	                                      boolean fixedsamplelocations);

}