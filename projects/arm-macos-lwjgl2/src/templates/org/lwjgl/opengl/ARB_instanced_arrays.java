
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_instanced_arrays {

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetVertexAttribdv,
	 * GetVertexAttribfv, and GetVertexAttribiv:
	 */
	int GL_VERTEX_ATTRIB_ARRAY_DIVISOR_ARB = 0x88FE;

	void glVertexAttribDivisorARB(@GLuint int index, @GLuint int divisor);

}