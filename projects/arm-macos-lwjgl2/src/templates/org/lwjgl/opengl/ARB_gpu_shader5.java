
package org.lwjgl.opengl;

public interface ARB_gpu_shader5 {

	/** Accepted by the &lt;pname&gt; parameter of GetProgramiv: */
	int GL_GEOMETRY_SHADER_INVOCATIONS = 0x887F;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * GetDoublev, and GetInteger64v:
	 */
	int GL_MAX_GEOMETRY_SHADER_INVOCATIONS = 0x8E5A;
	int GL_MIN_FRAGMENT_INTERPOLATION_OFFSET = 0x8E5B;
	int GL_MAX_FRAGMENT_INTERPOLATION_OFFSET = 0x8E5C;
	int GL_FRAGMENT_INTERPOLATION_OFFSET_BITS = 0x8E5D;
	int GL_MAX_VERTEX_STREAMS = 0x8E71;

}