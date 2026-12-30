
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLvoid;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import javax.lang.model.type.TypeKind;

public interface AMD_multi_draw_indirect {

	void glMultiDrawArraysIndirectAMD(@GLenum int mode,
	                                  @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 4 * 4 : stride) * primcount") @Const @GLvoid ByteBuffer indirect,
	                                  @GLsizei int primcount,
	                                  @GLsizei int stride);

	@Alternate("glMultiDrawArraysIndirectAMD")
	void glMultiDrawArraysIndirectAMD(@GLenum int mode,
	                                  @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 4 : stride >> 2) * primcount") @Const @GLvoid(TypeKind.INT) IntBuffer indirect,
	                                  @GLsizei int primcount,
	                                  @GLsizei int stride);

	void glMultiDrawElementsIndirectAMD(@GLenum int mode,
	                                    @GLenum int type,
	                                    @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 5 * 4 : stride) * primcount") @Const @GLvoid ByteBuffer indirect,
	                                    @GLsizei int primcount,
	                                    @GLsizei int stride);

	@Alternate("glMultiDrawElementsIndirectAMD")
	void glMultiDrawElementsIndirectAMD(@GLenum int mode,
	                                    @GLenum int type,
	                                    @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 5 : stride >> 2) * primcount") @Const @GLvoid(TypeKind.INT) IntBuffer indirect,
	                                    @GLsizei int primcount,
	                                    @GLsizei int stride);

}