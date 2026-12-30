
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLintptr;
import org.lwjgl.util.generator.opengl.GLsizeiptr;

public interface ARB_copy_buffer {

	/**
	 * Accepted by the target parameters of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, UnmapBuffer, GetBufferSubData,
	 * GetBufferPointerv, MapBufferRange, FlushMappedBufferRange,
	 * GetBufferParameteriv, BindBufferRange, BindBufferBase,
	 * and CopyBufferSubData:
	 */
	int GL_COPY_READ_BUFFER = 0x8F36;
	int GL_COPY_WRITE_BUFFER = 0x8F37;

	@Reuse("GL31")
	void glCopyBufferSubData(@GLenum int readTarget, @GLenum int writeTarget,
	                         @GLintptr long readOffset, @GLintptr long writeOffset,
	                         @GLsizeiptr long size);

}