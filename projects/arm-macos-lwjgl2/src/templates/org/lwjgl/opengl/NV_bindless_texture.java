
package org.lwjgl.opengl;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.StripPostfix;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;
import org.lwjgl.util.generator.opengl.GLuint64;

import java.nio.LongBuffer;

public interface NV_bindless_texture {

	@GLuint64
	long glGetTextureHandleNV(@GLuint int texture);

	@GLuint64
	long glGetTextureSamplerHandleNV(@GLuint int texture, @GLuint int sampler);

	void glMakeTextureHandleResidentNV(@GLuint64 long handle);

	void glMakeTextureHandleNonResidentNV(@GLuint64 long handle);

	@GLuint64
	long glGetImageHandleNV(@GLuint int texture, int level, boolean layered,
	                        int layer, @GLenum int format);

	void glMakeImageHandleResidentNV(@GLuint64 long handle, @GLenum int access);

	void glMakeImageHandleNonResidentNV(@GLuint64 long handle);

	void glUniformHandleui64NV(int location, @GLuint64 long value);

	@StripPostfix("value")
	void glUniformHandleui64vNV(int location, @AutoSize("value") @GLsizei int count, @Const @GLuint64 LongBuffer value);

	void glProgramUniformHandleui64NV(@GLuint int program, int location,
	                                  @GLuint64 long value);

	@StripPostfix("values")
	void glProgramUniformHandleui64vNV(@GLuint int program, int location,
	                                   @AutoSize("values") @GLsizei int count, @Const @GLuint64 LongBuffer values);

	boolean glIsTextureHandleResidentNV(@GLuint64 long handle);

	boolean glIsImageHandleResidentNV(@GLuint64 long handle);

}