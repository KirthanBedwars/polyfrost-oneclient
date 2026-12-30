
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLfloat;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.*;

public interface EXT_vertex_weighting {
	int GL_MODELVIEW0_STACK_DEPTH_EXT = 0x0BA3;
	int GL_MODELVIEW1_STACK_DEPTH_EXT = 0x8502;
	int GL_MODELVIEW0_MATRIX_EXT = 0x0BA6;
	int GL_MODELVIEW1_MATRIX_EXT = 0x8506;
	int GL_VERTEX_WEIGHTING_EXT = 0x8509;
	int GL_MODELVIEW0_EXT = 0x1700;
	int GL_MODELVIEW1_EXT = 0x850A;
	int GL_CURRENT_VERTEX_WEIGHT_EXT = 0x850B;
	int GL_VERTEX_WEIGHT_ARRAY_EXT = 0x850C;
	int GL_VERTEX_WEIGHT_ARRAY_SIZE_EXT = 0x850D;
	int GL_VERTEX_WEIGHT_ARRAY_TYPE_EXT = 0x850E;
	int GL_VERTEX_WEIGHT_ARRAY_STRIDE_EXT = 0x850F;
	int GL_VERTEX_WEIGHT_ARRAY_POINTER_EXT = 0x8510;

	@NoErrorCheck
	void glVertexWeightfEXT(float weight);

	void glVertexWeightPointerEXT(@GLsizei int size, @AutoType("pPointer") @GLenum int type, @GLsizei int stride,
	                              @CachedReference
	                              @BufferObject(BufferKind.ArrayVBO)
	                              @Check
	                              @Const
	                              @GLfloat Buffer pPointer);
}
