
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;

import java.nio.*;

public interface NV_register_combiners2 {
	int GL_PER_STAGE_CONSTANTS_NV = 0x8535;

	@StripPostfix("params")
	void glCombinerStageParameterfvNV(@GLenum int stage, @GLenum int pname, @Const @Check("4") FloatBuffer params);

	@StripPostfix("params")
	void glGetCombinerStageParameterfvNV(@GLenum int stage, @GLenum int pname, @OutParameter @Check("4") FloatBuffer params);
}
