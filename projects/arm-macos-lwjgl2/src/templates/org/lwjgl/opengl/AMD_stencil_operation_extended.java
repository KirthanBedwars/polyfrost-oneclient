
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLuint;

public interface AMD_stencil_operation_extended {

	/**
	 * Accepted by the &lt;sfail&gt;, &lt;dpfail&gt; and &lt;dppass&gt; parameters of StencilOp
	 * and StencilOpSeparate:
	 */
	int GL_SET_AMD           = 0x874A,
		GL_REPLACE_VALUE_AMD = 0x874B;

	/**
	 * Accepted by the &lt;param&gt; parameter of GetIntegerv, GetFloatv, GetBooleanv
	 * GetDoublev and GetInteger64v:
	 */
	int GL_STENCIL_OP_VALUE_AMD      = 0x874C,
		GL_STENCIL_BACK_OP_VALUE_AMD = 0x874D;

	void glStencilOpValueAMD(@GLenum int face, @GLuint int value);

}