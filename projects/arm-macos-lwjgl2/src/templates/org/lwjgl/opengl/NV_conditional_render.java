
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface NV_conditional_render {

	/**
	 *  Accepted by the &lt;mode&gt; parameter of BeginConditionalRenderNV:
	 */
	int GL_QUERY_WAIT_NV = 0x8E13;
	int GL_QUERY_NO_WAIT_NV = 0x8E14;
	int GL_QUERY_BY_REGION_WAIT_NV = 0x8E15;
	int GL_QUERY_BY_REGION_NO_WAIT_NV = 0x8E16;

	void glBeginConditionalRenderNV(@GLuint int id, @GLenum int mode);
	void glEndConditionalRenderNV();

}