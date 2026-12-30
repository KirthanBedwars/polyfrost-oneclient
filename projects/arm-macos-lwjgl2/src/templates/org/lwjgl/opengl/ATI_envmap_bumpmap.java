
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;

import java.nio.*;

public interface ATI_envmap_bumpmap {
	int GL_BUMP_ROT_MATRIX_ATI = 0x8775;
	int GL_BUMP_ROT_MATRIX_SIZE_ATI = 0x8776;
	int GL_BUMP_NUM_TEX_UNITS_ATI = 0x8777;
	int GL_BUMP_TEX_UNITS_ATI = 0x8778;
	int GL_DUDV_ATI = 0x8779;
	int GL_DU8DV8_ATI = 0x877A;
	int GL_BUMP_ENVMAP_ATI = 0x877B;
	int GL_BUMP_TARGET_ATI = 0x877C;

	@StripPostfix("param")
	void glTexBumpParameterfvATI(@GLenum int pname, @Check("4") @Const FloatBuffer param);

	@StripPostfix("param")
	void glTexBumpParameterivATI(@GLenum int pname, @Check("4") @Const IntBuffer param);

	@StripPostfix("param")
	void glGetTexBumpParameterfvATI(@GLenum int pname, @OutParameter @Check("4") FloatBuffer param);

	@StripPostfix("param")
	void glGetTexBumpParameterivATI(@GLenum int pname, @OutParameter @Check("4") IntBuffer param);
}
