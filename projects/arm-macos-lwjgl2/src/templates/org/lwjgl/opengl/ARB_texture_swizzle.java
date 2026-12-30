
package org.lwjgl.opengl;

public interface ARB_texture_swizzle {

	/**
	 * Accepted by the &lt;pname&gt; parameters of TexParameteri,
	 * TexParameterf, TexParameteriv, TexParameterfv,
	 * GetTexParameterfv, and GetTexParameteriv:
	 */
	int GL_TEXTURE_SWIZZLE_R = 0x8E42;
	int GL_TEXTURE_SWIZZLE_G = 0x8E43;
	int GL_TEXTURE_SWIZZLE_B = 0x8E44;
	int GL_TEXTURE_SWIZZLE_A = 0x8E45;

	/**
	 * Accepted by the &lt;pname&gt; parameters of TexParameteriv,
	 * TexParameterfv, GetTexParameterfv, and GetTexParameteriv:
	 */
	int GL_TEXTURE_SWIZZLE_RGBA = 0x8E46;

}