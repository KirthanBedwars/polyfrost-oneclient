
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;

import java.nio.*;

public interface EXT_point_parameters {
	int GL_POINT_SIZE_MIN_EXT = 0x8126;
	int GL_POINT_SIZE_MAX_EXT = 0x8127;
	int GL_POINT_FADE_THRESHOLD_SIZE_EXT = 0x8128;
	int GL_DISTANCE_ATTENUATION_EXT = 0x8129;

	void glPointParameterfEXT(@GLenum int pname, float param);

	@StripPostfix("pfParams")
	void glPointParameterfvEXT(@GLenum int pname, @Check("4") @Const FloatBuffer pfParams);
}
