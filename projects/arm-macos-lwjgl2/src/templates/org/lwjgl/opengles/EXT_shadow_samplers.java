
package org.lwjgl.opengles;

public interface EXT_shadow_samplers {

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameterf, TexParameteri,
	 * TexParameterfv, TexParameteriv, GetTexParameterfv, and GetTexParameteriv:
	 */
	int GL_TEXTURE_COMPARE_MODE_EXT = 0x884C,
		GL_TEXTURE_COMPARE_FUNC_EXT = 0x884D;

	/**
	 * Accepted by the &lt;param&gt; parameter of TexParameterf, TexParameteri,
	 * TexParameterfv, and TexParameteriv when the &lt;pname&gt; parameter is
	 * TEXTURE_COMPARE_MODE_EXT:
	 */
	int GL_COMPARE_REF_TO_TEXTURE_EXT = 0x884E;

}