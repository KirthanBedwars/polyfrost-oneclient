
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

public interface APPLE_vertex_program_evaluators {

	/**
	 * Accepted by the &lt;pname&gt; parameter of EnableVertexAttribAPPLE,
	 * DisableVertexAttribAPPLE, and IsVertexAttribEnabledAPPLE.
	 */
	int GL_VERTEX_ATTRIB_MAP1_APPLE = 0x8A00;
	int GL_VERTEX_ATTRIB_MAP2_APPLE = 0x8A01;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetVertexAttribdvARB,
	 * GetVertexAttribfvARB, and GetVertexAttribivARB.
	 */
	int GL_VERTEX_ATTRIB_MAP1_SIZE_APPLE = 0x8A02;
	int GL_VERTEX_ATTRIB_MAP1_COEFF_APPLE = 0x8A03;
	int GL_VERTEX_ATTRIB_MAP1_ORDER_APPLE = 0x8A04;
	int GL_VERTEX_ATTRIB_MAP1_DOMAIN_APPLE = 0x8A05;
	int GL_VERTEX_ATTRIB_MAP2_SIZE_APPLE = 0x8A06;
	int GL_VERTEX_ATTRIB_MAP2_COEFF_APPLE = 0x8A07;
	int GL_VERTEX_ATTRIB_MAP2_ORDER_APPLE = 0x8A08;
	int GL_VERTEX_ATTRIB_MAP2_DOMAIN_APPLE = 0x8A09;

	void glEnableVertexAttribAPPLE(@GLuint int index, @GLenum int pname);

	void glDisableVertexAttribAPPLE(@GLuint int index, @GLenum int pname);

	boolean glIsVertexAttribEnabledAPPLE(@GLuint int index, @GLenum int pname);

	void glMapVertexAttrib1dAPPLE(@GLuint int index, @GLuint int size, double u1, double u2,
	                              int stride, int order, @Check @Const DoubleBuffer points);

	void glMapVertexAttrib1fAPPLE(@GLuint int index, @GLuint int size, float u1, float u2,
	                              int stride, int order, @Check @Const FloatBuffer points);

	void glMapVertexAttrib2dAPPLE(@GLuint int index, @GLuint int size, double u1, double u2,
	                              int ustride, int uorder, double v1, double v2, int vstride, int vorder,
	                              @Check @Const DoubleBuffer points);

	void glMapVertexAttrib2fAPPLE(@GLuint int index, @GLuint int size, float u1, float u2,
	                              int ustride, int uorder, float v1, float v2, int vstride, int vorder,
	                              @Check @Const FloatBuffer points);

}