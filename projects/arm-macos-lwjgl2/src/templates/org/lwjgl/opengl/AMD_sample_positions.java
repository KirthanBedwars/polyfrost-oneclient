
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.StripPostfix;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.FloatBuffer;

public interface AMD_sample_positions {

	/** Accepted by the &lt;pname&gt; parameter of GetFloatv: */
	int GL_SUBSAMPLE_DISTANCE_AMD = 0x883F;

	@StripPostfix("val")
	void glSetMultisamplefvAMD(@GLenum int pname, @GLuint int index, @Check("2") @Const FloatBuffer val);

}