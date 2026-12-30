
package org.lwjgl.opengl;

import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.StripPostfix;
import org.lwjgl.util.generator.opengl.*;

import java.nio.LongBuffer;

public interface ARB_bindless_texture {

	/** Accepted by the &lt;type&gt; parameter of VertexAttribLPointer: */
	int GL_UNSIGNED_INT64_ARB = 0x140F;

	@GLuint64
	long glGetTextureHandleARB(@GLuint int texture);

	@GLuint64
	long glGetTextureSamplerHandleARB(@GLuint int texture, @GLuint int sampler);

	void glMakeTextureHandleResidentARB(@GLuint64 long handle);

	void glMakeTextureHandleNonResidentARB(@GLuint64 long handle);

	@GLuint64
	long glGetImageHandleARB(@GLuint int texture, int level, boolean layered, int layer, @GLenum int format);

	void glMakeImageHandleResidentARB(@GLuint64 long handle, @GLenum int access);

	void glMakeImageHandleNonResidentARB(@GLuint64 long handle);

	void glUniformHandleui64ARB(int location, @GLuint64 long value);

	@StripPostfix("value")
	void glUniformHandleui64vARB(int location, @AutoSize("value") @GLsizei int count, @Const @GLuint64 LongBuffer value);

	void glProgramUniformHandleui64ARB(@GLuint int program, int location, @GLuint64 long value);

	@StripPostfix("values")
	void glProgramUniformHandleui64vARB(@GLuint int program, int location, @AutoSize("values") @GLsizei int count, @Const @GLuint64 LongBuffer values);

	boolean glIsTextureHandleResidentARB(@GLuint64 long handle);

	boolean glIsImageHandleResidentARB(@GLuint64 long handle);

	void glVertexAttribL1ui64ARB(@GLuint int index, @GLuint64EXT long x);

	@StripPostfix("v")
	void glVertexAttribL1ui64vARB(@GLuint int index, @Check("1") @Const @GLuint64EXT LongBuffer v);

	@StripPostfix("params")
	void glGetVertexAttribLui64vARB(@GLuint int index, @GLenum int pname, @Check("4") @GLuint64EXT LongBuffer params);

}