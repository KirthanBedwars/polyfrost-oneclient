
package org.lwjgl.opengl;

public interface EXT_packed_depth_stencil {

	/**
	 Accepted by the &lt;format&gt; parameter of DrawPixels, ReadPixels,
	 TexImage1D, TexImage2D, TexImage3D, TexSubImage1D, TexSubImage2D,
	 TexSubImage3D, and GetTexImage, by the &lt;type&gt; parameter of
	 CopyPixels, by the &lt;internalformat&gt; parameter of TexImage1D,
	 TexImage2D, TexImage3D, CopyTexImage1D, CopyTexImage2D, and
	 RenderbufferStorageEXT, and returned in the &lt;data&gt; parameter of
	 GetTexLevelParameter and GetRenderbufferParameterivEXT.
	 */
	int GL_DEPTH_STENCIL_EXT = 0x84F9;

	/**
	 Accepted by the &lt;type&gt; parameter of DrawPixels, ReadPixels,
	 TexImage1D, TexImage2D, TexImage3D, TexSubImage1D, TexSubImage2D,
	 TexSubImage3D, and GetTexImage.
	 */
	int GL_UNSIGNED_INT_24_8_EXT = 0x84FA;

	/**
	 Accepted by the &lt;internalformat&gt; parameter of TexImage1D,
	 TexImage2D, TexImage3D, CopyTexImage1D, CopyTexImage2D, and
	 RenderbufferStorageEXT, and returned in the &lt;data&gt; parameter of
	 GetTexLevelParameter and GetRenderbufferParameterivEXT.
	 */
	int GL_DEPTH24_STENCIL8_EXT = 0x88F0;

	/**
	 Accepted by the &lt;value&gt; parameter of GetTexLevelParameter.
	 */
	int GL_TEXTURE_STENCIL_SIZE_EXT = 0x88F1;

}
