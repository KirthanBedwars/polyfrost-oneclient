
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;

import java.nio.*;

public interface NV_point_sprite {
	int GL_POINT_SPRITE_NV = 0x8861;
	int GL_COORD_REPLACE_NV = 0x8862;
	int GL_POINT_SPRITE_R_MODE_NV = 0x8863;

	void glPointParameteriNV(@GLenum int pname, int param);

	@StripPostfix("params")
	void glPointParameterivNV(@GLenum int pname, @Check("4") @Const IntBuffer params);
}
