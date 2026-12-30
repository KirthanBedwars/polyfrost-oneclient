
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;
import java.nio.DoubleBuffer;

@Dependent
public interface EXT_vertex_attrib_64bit {

	/** Returned in the &lt;type&gt; parameter of GetActiveAttrib: */
	int GL_DOUBLE_VEC2_EXT = 0x8FFC;
	int GL_DOUBLE_VEC3_EXT = 0x8FFD;
	int GL_DOUBLE_VEC4_EXT = 0x8FFE;
	int GL_DOUBLE_MAT2_EXT = 0x8F46;
	int GL_DOUBLE_MAT3_EXT = 0x8F47;
	int GL_DOUBLE_MAT4_EXT = 0x8F48;
	int GL_DOUBLE_MAT2x3_EXT = 0x8F49;
	int GL_DOUBLE_MAT2x4_EXT = 0x8F4A;
	int GL_DOUBLE_MAT3x2_EXT = 0x8F4B;
	int GL_DOUBLE_MAT3x4_EXT = 0x8F4C;
	int GL_DOUBLE_MAT4x2_EXT = 0x8F4D;
	int GL_DOUBLE_MAT4x3_EXT = 0x8F4E;

	void glVertexAttribL1dEXT(@GLuint int index, double x);

	void glVertexAttribL2dEXT(@GLuint int index, double x, double y);

	void glVertexAttribL3dEXT(@GLuint int index, double x, double y, double z);

	void glVertexAttribL4dEXT(@GLuint int index, double x, double y, double z, double w);

	@StripPostfix("v")
	void glVertexAttribL1dvEXT(@GLuint int index, @Const @Check("1") DoubleBuffer v);

	@StripPostfix("v")
	void glVertexAttribL2dvEXT(@GLuint int index, @Const @Check("2") DoubleBuffer v);

	@StripPostfix("v")
	void glVertexAttribL3dvEXT(@GLuint int index, @Const @Check("3") DoubleBuffer v);

	@StripPostfix("v")
	void glVertexAttribL4dvEXT(@GLuint int index, @Const @Check("4") DoubleBuffer v);

	void glVertexAttribLPointerEXT(@GLuint int index, int size, @Constant("GL11.GL_DOUBLE") @GLenum int type, @GLsizei int stride,
	                               @CachedReference(index = "index", name = "glVertexAttribPointer_buffer")
	                               @BufferObject(BufferKind.ArrayVBO)
	                               @Check @Const @GLdouble Buffer pointer);

	@StripPostfix("params")
	void glGetVertexAttribLdvEXT(@GLuint int index, @GLenum int pname, @OutParameter @Check("4") DoubleBuffer params);

	@Reuse("ARBVertexAttrib64bit")
	@Dependent("GL_EXT_direct_state_access")
	void glVertexArrayVertexAttribLOffsetEXT(@GLuint int vaobj, @GLuint int buffer, @GLuint int index, int size, @GLenum int type, @GLsizei int stride, @GLintptr long offset);

}