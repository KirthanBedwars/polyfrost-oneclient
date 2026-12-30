
package org.lwjgl.opengles;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

public interface EXT_multiview_draw_buffers {

	/** Accepted by the &lt;location&gt; parameter of DrawBuffersIndexedEXT: */
	int GL_COLOR_ATTACHMENT_EXT = 0x90F0,
		GL_MULTIVIEW_EXT        = 0x90F1;

	/** Accepted by the &lt;target&gt; parameter of GetIntegeri_EXT: */
	int GL_DRAW_BUFFER_EXT = 0x0C01,
		GL_READ_BUFFER_EXT = 0x0C02;

	/** Accepted by the &lt;target&gt; parameter of GetInteger: */
	int GL_MAX_MULTIVIEW_BUFFERS_EXT = 0x90F2;

	void glReadBufferIndexedEXT(@GLenum int src, int index);

	void glDrawBuffersIndexedEXT(@AutoSize("indices") int n, @Check("indices.remaining()") @Const @GLenum IntBuffer location,
	                             @Const IntBuffer indices);

	@StripPostfix("data")
	void glGetIntegeri_vEXT(@GLenum int target, @GLuint int index, @OutParameter @Check("4") IntBuffer data);

	@Alternate("glGetIntegeri_vEXT")
	@GLreturn("data")
	@StripPostfix("data")
	void glGetIntegeri_vEXT2(@GLenum int value, @GLuint int index, @OutParameter IntBuffer data);

}