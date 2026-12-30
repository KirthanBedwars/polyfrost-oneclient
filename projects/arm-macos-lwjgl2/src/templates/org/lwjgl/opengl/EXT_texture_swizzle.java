
package org.lwjgl.opengl;

public interface EXT_texture_swizzle {

	/**
	 * Accepted by the &lt;pname&gt; parameters of TexParameteri,
	 * TexParameterf, TexParameteriv, TexParameterfv,
	 * GetTexParameterfv, and GetTexParameteriv:
	 */
	int GL_TEXTURE_SWIZZLE_R_EXT = 0x8E42;
	int GL_TEXTURE_SWIZZLE_G_EXT = 0x8E43;
	int GL_TEXTURE_SWIZZLE_B_EXT = 0x8E44;
	int GL_TEXTURE_SWIZZLE_A_EXT = 0x8E45;

	/**
	 * Accepted by the &lt;pname&gt; parameters of TexParameteriv,
	 * TexParameterfv, GetTexParameterfv, and GetTexParameteriv:
	 */
	int GL_TEXTURE_SWIZZLE_RGBA_EXT = 0x8E46;

}