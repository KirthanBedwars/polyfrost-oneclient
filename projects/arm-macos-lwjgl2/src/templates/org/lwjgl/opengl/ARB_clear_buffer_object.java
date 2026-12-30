
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.ByteBuffer;

@Dependent
public interface ARB_clear_buffer_object {

	@Reuse("GL43")
	void glClearBufferData(@GLenum int target,
	                       @GLenum int internalformat,
	                       @GLenum int format,
	                       @GLenum int type,
	                       @Check("1") @Const @GLvoid ByteBuffer data);

	@Reuse("GL43")
	void glClearBufferSubData(@GLenum int target,
	                          @GLenum int internalformat,
	                          @GLintptr long offset,
	                          @GLsizeiptr long size,
	                          @GLenum int format,
	                          @GLenum int type,
	                          @Check("1") @Const @GLvoid ByteBuffer data);

	@Dependent("GL_EXT_direct_state_access")
	void glClearNamedBufferDataEXT(@GLuint int buffer,
	                               @GLenum int internalformat,
	                               @GLenum int format,
	                               @GLenum int type,
	                               @Check("1") @Const @GLvoid ByteBuffer data);

	@Dependent("GL_EXT_direct_state_access")
	void glClearNamedBufferSubDataEXT(@GLuint int buffer,
	                                  @GLenum int internalformat,
	                                  @GLintptr long offset,
	                                  @GLsizeiptr long size,
	                                  @GLenum int format,
	                                  @GLenum int type,
	                                  @Check("1") @GLvoid ByteBuffer data);

}