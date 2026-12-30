
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLintptr;
import org.lwjgl.util.generator.opengl.GLsizeiptr;

public interface ARB_sparse_buffer {

	/** Accepted as part of the the &lt;flags&gt; parameter to BufferStorage */
	int GL_SPARSE_STORAGE_BIT_ARB = 0x0400;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetDoublev, GetFloatv,
	 * GetIntegerv, and GetInteger64v:
	 */
	int GL_SPARSE_BUFFER_PAGE_SIZE_ARB = 0x82F8;

	void glBufferPageCommitmentARB(@GLenum int target, @GLintptr long offset, @GLsizeiptr long size, boolean commit);

}