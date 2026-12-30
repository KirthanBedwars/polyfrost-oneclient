
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLintptr;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLvoid;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import javax.lang.model.type.TypeKind;

public interface ARB_indirect_parameters {

	/**
	 * Accepted by the &lt;target&gt; parameters of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, UnmapBuffer, GetBufferSubData,
	 * GetBufferPointerv, MapBufferRange, FlushMappedBufferRange,
	 * GetBufferParameteriv, and CopyBufferSubData:
	 */
	int GL_PARAMETER_BUFFER_ARB = 0x80EE;

	/**
	 * Accepted by the &lt;value&gt; parameter of GetIntegerv, GetBooleanv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_PARAMETER_BUFFER_BINDING_ARB = 0x80EF;

	void glMultiDrawArraysIndirectCountARB(@GLenum int mode,
	                                       @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 4 * 4 : stride) * maxdrawcount") @Const @GLvoid ByteBuffer indirect,
	                                       @GLintptr long drawcount,
	                                       @GLsizei int maxdrawcount,
	                                       @GLsizei int stride);

	@Alternate("glMultiDrawArraysIndirectCountARB")
	void glMultiDrawArraysIndirectCountARB(@GLenum int mode,
	                                       @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 4 : stride >> 2) * maxdrawcount") @Const @GLvoid(TypeKind.INT) IntBuffer indirect,
	                                       @GLintptr long drawcount,
	                                       @GLsizei int maxdrawcount,
	                                       @GLsizei int stride);

	void glMultiDrawElementsIndirectCountARB(@GLenum int mode,
	                                         @GLenum int type,
	                                         @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 5 * 4 : stride) * maxdrawcount") @Const @GLvoid ByteBuffer indirect,
	                                         @GLintptr long drawcount,
	                                         @GLsizei int maxdrawcount,
	                                         @GLsizei int stride);

	@Alternate("glMultiDrawElementsIndirectCountARB")
	void glMultiDrawElementsIndirectCountARB(@GLenum int mode,
	                                         @GLenum int type,
	                                         @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 5 : stride >> 2) * maxdrawcount") @Const @GLvoid(TypeKind.INT) IntBuffer indirect,
	                                         @GLintptr long drawcount,
	                                         @GLsizei int maxdrawcount,
	                                         @GLsizei int stride);

}