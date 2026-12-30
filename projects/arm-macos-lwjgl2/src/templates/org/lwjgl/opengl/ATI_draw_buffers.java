
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.*;

public interface ATI_draw_buffers {

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_MAX_DRAW_BUFFERS_ATI = 0x8824;
	int GL_DRAW_BUFFER0_ATI = 0x8825;
	int GL_DRAW_BUFFER1_ATI = 0x8826;
	int GL_DRAW_BUFFER2_ATI = 0x8827;
	int GL_DRAW_BUFFER3_ATI = 0x8828;
	int GL_DRAW_BUFFER4_ATI = 0x8829;
	int GL_DRAW_BUFFER5_ATI = 0x882A;
	int GL_DRAW_BUFFER6_ATI = 0x882B;
	int GL_DRAW_BUFFER7_ATI = 0x882C;
	int GL_DRAW_BUFFER8_ATI = 0x882D;
	int GL_DRAW_BUFFER9_ATI = 0x882E;
	int GL_DRAW_BUFFER10_ATI = 0x882F;
	int GL_DRAW_BUFFER11_ATI = 0x8830;
	int GL_DRAW_BUFFER12_ATI = 0x8831;
	int GL_DRAW_BUFFER13_ATI = 0x8832;
	int GL_DRAW_BUFFER14_ATI = 0x8833;
	int GL_DRAW_BUFFER15_ATI = 0x8834;

	void glDrawBuffersATI(@AutoSize("buffers") @GLsizei int size, @Const @GLenum IntBuffer buffers);

	@Alternate("glDrawBuffersATI")
	void glDrawBuffersATI(@Constant("1") @GLsizei int size, @Constant(value = "APIUtil.getInt(caps, buffer)", keepParam = true) int buffer);
}
