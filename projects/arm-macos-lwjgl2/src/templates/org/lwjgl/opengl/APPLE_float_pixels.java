
package org.lwjgl.opengl;

public interface APPLE_float_pixels {

	/**
	 * Accepted by the  parameters of DrawPixels, ReadPixels, TexImage1D,
	 * TexImage2D, TexImage3D, TexSubImage1D, TexSubImage2D, TexSubImage3D, and
	 * GetTexImage:
	 */
	int GL_HALF_APPLE = 0x140B;

	/** Accepted by the GetBooleanv: */
	int GL_COLOR_FLOAT_APPLE = 0x8A0F;

	/**
	 * Accepted by the  parameter of TexImage1D,
	 * TexImage2D, and TexImage3D:
	 */
	int GL_RGBA_FLOAT32_APPLE = 0x8814;
	int GL_RGB_FLOAT32_APPLE = 0x8815;
	int GL_ALPHA_FLOAT32_APPLE = 0x8816;
	int GL_INTENSITY_FLOAT32_APPLE = 0x8817;
	int GL_LUMINANCE_FLOAT32_APPLE = 0x8818;
	int GL_LUMINANCE_ALPHA_FLOAT32_APPLE = 0x8819;
	int GL_RGBA_FLOAT16_APPLE = 0x881A;
	int GL_RGB_FLOAT16_APPLE = 0x881B;
	int GL_ALPHA_FLOAT16_APPLE = 0x881C;
	int GL_INTENSITY_FLOAT16_APPLE = 0x881D;
	int GL_LUMINANCE_FLOAT16_APPLE = 0x881E;
	int GL_LUMINANCE_ALPHA_FLOAT16_APPLE = 0x881F;

}