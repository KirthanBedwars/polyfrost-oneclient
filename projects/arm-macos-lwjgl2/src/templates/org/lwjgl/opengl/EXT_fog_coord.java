
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLdouble;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLfloat;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.*;

public interface EXT_fog_coord {
	int GL_FOG_COORDINATE_SOURCE_EXT = 0x8450;
	int GL_FOG_COORDINATE_EXT = 0x8451;
	int GL_FRAGMENT_DEPTH_EXT = 0x8452;
	int GL_CURRENT_FOG_COORDINATE_EXT = 0x8453;
	int GL_FOG_COORDINATE_ARRAY_TYPE_EXT = 0x8454;
	int GL_FOG_COORDINATE_ARRAY_STRIDE_EXT = 0x8455;
	int GL_FOG_COORDINATE_ARRAY_POINTER_EXT = 0x8456;
	int GL_FOG_COORDINATE_ARRAY_EXT = 0x8457;

	void glFogCoordfEXT(float coord);

	void glFogCoorddEXT(double coord);

	void glFogCoordPointerEXT(@AutoType("data") @GLenum int type, @GLsizei int stride,
	                          @CachedReference
	                          @BufferObject(BufferKind.ArrayVBO)
	                          @Check
	                          @Const
	                          @GLfloat
	                          @GLdouble Buffer data);
}
