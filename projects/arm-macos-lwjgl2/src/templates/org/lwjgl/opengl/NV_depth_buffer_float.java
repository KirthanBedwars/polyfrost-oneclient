
package org.lwjgl.opengl;

public interface NV_depth_buffer_float {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexImage1D, TexImage2D,
	 * TexImage3D, CopyTexImage1D, CopyTexImage2D, and RenderbufferStorageEXT,
	 * and returned in the &lt;data&gt; parameter of GetTexLevelParameter and
	 * GetRenderbufferParameterivEXT:
	 */
	int GL_DEPTH_COMPONENT32F_NV = 0x8DAB;
	int GL_DEPTH32F_STENCIL8_NV = 0x8DAC;

	/**
	 * Accepted by the &lt;type&gt; parameter of DrawPixels, ReadPixels, TexImage1D,
	 * TexImage2D, TexImage3D, TexSubImage1D, TexSubImage2D, TexSubImage3D, and
	 * GetTexImage:
	 */
	int GL_FLOAT_32_UNSIGNED_INT_24_8_REV_NV = 0x8DAD;

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev:
	 */
	int GL_DEPTH_BUFFER_FLOAT_MODE_NV = 0x8DAF;

	void glDepthRangedNV(double n, double f);

	void glClearDepthdNV(double d);

	void glDepthBoundsdNV(double zmin, double zmax);

}