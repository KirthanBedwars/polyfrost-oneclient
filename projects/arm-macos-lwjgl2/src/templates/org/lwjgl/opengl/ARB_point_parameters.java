
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;

import java.nio.*;

public interface ARB_point_parameters {

	int GL_POINT_SIZE_MIN_ARB = 0x8126;
	int GL_POINT_SIZE_MAX_ARB = 0x8127;
	int GL_POINT_FADE_THRESHOLD_SIZE_ARB = 0x8128;
	int GL_POINT_DISTANCE_ATTENUATION_ARB = 0x8129;

	void glPointParameterfARB(@GLenum int pname, float param);

	@StripPostfix("pfParams")
	void glPointParameterfvARB(@GLenum int pname, @Check("4") @Const FloatBuffer pfParams);

}
