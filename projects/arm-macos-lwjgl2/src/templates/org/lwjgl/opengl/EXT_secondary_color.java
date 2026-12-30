
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;

public interface EXT_secondary_color {

	int GL_COLOR_SUM_EXT = 0x8458;
	int GL_CURRENT_SECONDARY_COLOR_EXT = 0x8459;
	int GL_SECONDARY_COLOR_ARRAY_SIZE_EXT = 0x845A;
	int GL_SECONDARY_COLOR_ARRAY_TYPE_EXT = 0x845B;
	int GL_SECONDARY_COLOR_ARRAY_STRIDE_EXT = 0x845C;
	int GL_SECONDARY_COLOR_ARRAY_POINTER_EXT = 0x845D;
	int GL_SECONDARY_COLOR_ARRAY_EXT = 0x845E;

	void glSecondaryColor3bEXT(byte red, byte green, byte blue);

	void glSecondaryColor3fEXT(float red, float green, float blue);

	void glSecondaryColor3dEXT(double red, double green, double blue);

	void glSecondaryColor3ubEXT(@GLubyte byte red, @GLubyte byte green, @GLubyte byte blue);

	void glSecondaryColorPointerEXT(int size, @AutoType("pPointer") @GLenum int type, @GLsizei int stride,
	                                @CachedReference
	                                @BufferObject(BufferKind.ArrayVBO)
	                                @Check
	                                @Const
	                                @GLbyte
	                                @GLubyte
	                                @GLfloat
	                                @GLdouble Buffer pPointer);
}
