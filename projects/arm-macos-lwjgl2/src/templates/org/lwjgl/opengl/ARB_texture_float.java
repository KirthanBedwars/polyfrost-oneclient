
package org.lwjgl.opengl;

public interface ARB_texture_float {

	/**
	 * Accepted by the &lt;value&gt; parameter of GetTexLevelParameter:
	 */
	int GL_TEXTURE_RED_TYPE_ARB = 0x8C10;
	int GL_TEXTURE_GREEN_TYPE_ARB = 0x8C11;
	int GL_TEXTURE_BLUE_TYPE_ARB = 0x8C12;
	int GL_TEXTURE_ALPHA_TYPE_ARB = 0x8C13;
	int GL_TEXTURE_LUMINANCE_TYPE_ARB = 0x8C14;
	int GL_TEXTURE_INTENSITY_TYPE_ARB = 0x8C15;
	int GL_TEXTURE_DEPTH_TYPE_ARB = 0x8C16;

	/**
	 * Returned by the &lt;params&gt; parameter of GetTexLevelParameter:
	 */
	int GL_UNSIGNED_NORMALIZED_ARB = 0x8C17;

	/**
	 * Accepted by the &lt;internalFormat&gt; parameter of TexImage1D,
	 * TexImage2D, and TexImage3D:
	 */
	int GL_RGBA32F_ARB = 0x8814;
	int GL_RGB32F_ARB = 0x8815;
	int GL_ALPHA32F_ARB = 0x8816;
	int GL_INTENSITY32F_ARB = 0x8817;
	int GL_LUMINANCE32F_ARB = 0x8818;
	int GL_LUMINANCE_ALPHA32F_ARB = 0x8819;
	int GL_RGBA16F_ARB = 0x881A;
	int GL_RGB16F_ARB = 0x881B;
	int GL_ALPHA16F_ARB = 0x881C;
	int GL_INTENSITY16F_ARB = 0x881D;
	int GL_LUMINANCE16F_ARB = 0x881E;
	int GL_LUMINANCE_ALPHA16F_ARB = 0x881F;
}
