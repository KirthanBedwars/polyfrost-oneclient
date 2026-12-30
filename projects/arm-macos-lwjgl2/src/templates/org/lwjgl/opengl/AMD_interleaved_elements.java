
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface AMD_interleaved_elements {

	/**
	 * Accepted by the &lt;pname&gt; parameter of VertexAttribParameteriAMD and
	 * GetVertexAttrib{iv|dv|fv|Iiv|Iuiv|Ldv}:
	 */
	int GL_VERTEX_ELEMENT_SWIZZLE_AMD = 0x91A4;

	/** Selected by the &lt;pname&gt; parameter of ProgramParameteri and GetProgramiv: */
	int GL_VERTEX_ID_SWIZZLE_AMD = 0x91A5;

	void glVertexAttribParameteriAMD(@GLuint int index, @GLenum int pname, int param);

}