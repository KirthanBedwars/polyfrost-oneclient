
package org.lwjgl.opengl;

import org.lwjgl.util.generator.BufferKind;
import org.lwjgl.util.generator.BufferObject;
import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLvoid;

import java.nio.ByteBuffer;

public interface NV_bindless_multi_draw_indirect {

	void glMultiDrawArraysIndirectBindlessNV(@GLenum int mode,
	                                         @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 20 + 24 * vertexBufferCount : stride) * drawCount") @Const @GLvoid ByteBuffer indirect,
	                                         @GLsizei int drawCount,
	                                         @GLsizei int stride,
	                                         int vertexBufferCount);

	void glMultiDrawElementsIndirectBindlessNV(@GLenum int mode,
	                                           @GLenum int type,
	                                           @BufferObject(BufferKind.IndirectBO) @Check("(stride == 0 ? 48 + 24 * vertexBufferCount : stride) * drawCount") @Const @GLvoid ByteBuffer indirect,
	                                           @GLsizei int drawCount,
	                                           @GLsizei int stride,
	                                           int vertexBufferCount);

}