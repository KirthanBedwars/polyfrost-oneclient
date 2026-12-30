
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;

public interface EXT_stencil_two_side {
	int GL_STENCIL_TEST_TWO_SIDE_EXT = 0x8910;
	int GL_ACTIVE_STENCIL_FACE_EXT = 0x8911;

	void glActiveStencilFaceEXT(@GLenum int face);
}
