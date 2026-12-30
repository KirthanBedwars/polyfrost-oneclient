
package org.lwjgl.opengles;

public interface EXT_texture_filter_anisotropic {

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetTexParameterfv,
	 * GetTexParameteriv, TexParameterf, TexParameterfv, TexParameteri,
	 * and TexParameteriv:
	 */
	int GL_TEXTURE_MAX_ANISOTROPY_EXT = 0x84FE;

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetBooleanv,
	 * GetFloatv, and GetIntegerv:
	 */
	int GL_MAX_TEXTURE_MAX_ANISOTROPY_EXT = 0x84FF;

}