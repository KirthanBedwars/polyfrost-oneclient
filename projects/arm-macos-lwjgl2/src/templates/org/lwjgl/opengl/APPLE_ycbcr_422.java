
package org.lwjgl.opengl;

public interface APPLE_ycbcr_422 {

	/**
	 * Accepted by the &lt;format&gt; parameter of DrawPixels, ReadPixels, TexImage1D,
	 * TexImage2D, GetTexImage, TexImage3D, TexSubImage1D, TexSubImage2D,
	 * TexSubImage3D, GetHistogram, GetMinmax, ConvolutionFilter1D,
	 * ConvolutionFilter2D, ConvolutionFilter3D, GetConvolutionFilter,
	 * SeparableFilter2D, SeparableFilter3D, GetSeparableFilter, ColorTable,
	 * GetColorTable:
	 */
	int GL_YCBCR_422_APPLE = 0x85B9;

	/**
	 * Accepted by the &lt;type&gt; parameter of DrawPixels, ReadPixels, TexImage1D,
	 * TexImage2D, GetTexImage, TexImage3D, TexSubImage1D, TexSubImage2D,
	 * TexSubImage3D, GetHistogram, GetMinmax, ConvolutionFilter1D,
	 * ConvolutionFilter2D, ConvolutionFilter3D, GetConvolutionFilter,
	 * SeparableFilter2D, SeparableFilter3D, GetSeparableFilter, ColorTable,
	 * GetColorTable:
	 */
	int GL_UNSIGNED_SHORT_8_8_APPLE = 0x85BA;
	int GL_UNSIGNED_SHORT_8_8_REV_APPLE = 0x85BB;

}