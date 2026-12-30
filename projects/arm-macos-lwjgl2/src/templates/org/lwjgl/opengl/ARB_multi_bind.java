
package org.lwjgl.opengl;

import org.lwjgl.PointerBuffer;
import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.*;

import java.nio.IntBuffer;

public interface ARB_multi_bind {

	@Reuse("GL44")
	void glBindBuffersBase(@GLenum int target, @GLuint int first, @GLsizei int count, @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer buffers);

	@Reuse("GL44")
	void glBindBuffersRange(@GLenum int target, @GLuint int first, @GLsizei int count,
	                        @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer buffers,
	                        @Check(value = "count", canBeNull = true) @Const @GLintptr PointerBuffer offsets,
	                        @Check(value = "count", canBeNull = true) @Const @GLsizeiptr PointerBuffer sizes);

	@Reuse("GL44")
	void glBindTextures(@GLuint int first, @GLsizei int count, @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer textures);

	@Reuse("GL44")
	void glBindSamplers(@GLuint int first, @GLsizei int count, @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer samplers);

	@Reuse("GL44")
	void glBindImageTextures(@GLuint int first, @GLsizei int count, @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer textures);

	@Reuse("GL44")
	void glBindVertexBuffers(@GLuint int first, @GLsizei int count,
	                         @Check(value = "count", canBeNull = true) @Const @GLuint IntBuffer buffers,
	                         @Check(value = "count", canBeNull = true) @Const @GLintptr PointerBuffer offsets,
	                         @Check(value = "count", canBeNull = true) @Const @GLsizei IntBuffer strides);

}