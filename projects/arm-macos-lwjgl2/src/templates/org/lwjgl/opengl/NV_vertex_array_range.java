
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.*;

public interface NV_vertex_array_range {
	int GL_VERTEX_ARRAY_RANGE_NV = 0x851D;
	int GL_VERTEX_ARRAY_RANGE_LENGTH_NV = 0x851E;
	int GL_VERTEX_ARRAY_RANGE_VALID_NV = 0x851F;
	int GL_MAX_VERTEX_ARRAY_RANGE_ELEMENT_NV = 0x8520;
	int GL_VERTEX_ARRAY_RANGE_POINTER_NV = 0x8521;

	void glVertexArrayRangeNV(@AutoSize("pPointer") @GLsizei int size,
	                          @Const
	                          @GLbyte
	                          @GLshort
	                          @GLint
	                          @GLfloat
	                          @GLdouble Buffer pPointer);

	void glFlushVertexArrayRangeNV();

	@PlatformDependent({Platform.WGL, Platform.GLX})
	@GLvoid
	@AutoSize("size")
	ByteBuffer glAllocateMemoryNV(int size, float readFrequency, float writeFrequency, float priority);

	@PlatformDependent({Platform.WGL, Platform.GLX})
	void glFreeMemoryNV(@Check @GLbyte Buffer pointer);
}
