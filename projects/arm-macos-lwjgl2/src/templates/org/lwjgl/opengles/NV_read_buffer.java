
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLenum;

public interface NV_read_buffer {

	int GL_READ_BUFFER_NV                        = 0x0C02,
		GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER_NV = 0x8CDC;

	void glReadBufferNV(@GLenum int mode);

}