
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;

import java.nio.*;

public interface ARB_transpose_matrix {
	int GL_TRANSPOSE_MODELVIEW_MATRIX_ARB = 0x84E3;
	int GL_TRANSPOSE_PROJECTION_MATRIX_ARB = 0x84E4;
	int GL_TRANSPOSE_TEXTURE_MATRIX_ARB = 0x84E5;
	int GL_TRANSPOSE_COLOR_MATRIX_ARB = 0x84E6;

	@StripPostfix("pfMtx")
	void glLoadTransposeMatrixfARB(@Check("16") @Const FloatBuffer pfMtx);

	@StripPostfix("pfMtx")
	void glMultTransposeMatrixfARB(@Check("16") @Const FloatBuffer pfMtx);
}
