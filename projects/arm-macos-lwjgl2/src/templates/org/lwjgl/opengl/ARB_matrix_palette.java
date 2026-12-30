
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.*;

public interface ARB_matrix_palette {

	int GL_MATRIX_PALETTE_ARB = 0x8840;
	int GL_MAX_MATRIX_PALETTE_STACK_DEPTH_ARB = 0x8841;
	int GL_MAX_PALETTE_MATRICES_ARB = 0x8842;
	int GL_CURRENT_PALETTE_MATRIX_ARB = 0x8843;
	int GL_MATRIX_INDEX_ARRAY_ARB = 0x8844;
	int GL_CURRENT_MATRIX_INDEX_ARB = 0x8845;
	int GL_MATRIX_INDEX_ARRAY_SIZE_ARB = 0x8846;
	int GL_MATRIX_INDEX_ARRAY_TYPE_ARB = 0x8847;
	int GL_MATRIX_INDEX_ARRAY_STRIDE_ARB = 0x8848;
	int GL_MATRIX_INDEX_ARRAY_POINTER_ARB = 0x8849;

	void glCurrentPaletteMatrixARB(int index);

	void glMatrixIndexPointerARB(int size, @AutoType("pPointer") @GLenum int type, @GLsizei int stride,
	                             @CachedReference
	                             @BufferObject(BufferKind.ArrayVBO)
	                             @Check
	                             @Const
	                             @GLubyte
	                             @GLushort
	                             @GLuint Buffer pPointer);

	@StripPostfix("pIndices")
	void glMatrixIndexubvARB(@AutoSize("pIndices") int size, @GLubyte ByteBuffer pIndices);

	@StripPostfix("pIndices")
	void glMatrixIndexusvARB(@AutoSize("pIndices") int size, @GLushort ShortBuffer pIndices);

	@StripPostfix("pIndices")
	void glMatrixIndexuivARB(@AutoSize("pIndices") int size, @GLuint IntBuffer pIndices);
}
