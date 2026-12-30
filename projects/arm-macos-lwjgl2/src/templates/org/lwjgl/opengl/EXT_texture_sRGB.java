
package org.lwjgl.opengl;

public interface EXT_texture_sRGB {

	/**
	 Accepted by the &lt;internalformat&gt; parameter of TexImage1D, TexImage2D,
	 TexImage3D, CopyTexImage1D, CopyTexImage2D.
	 */
	int GL_SRGB_EXT = 0x8C40;
	int GL_SRGB8_EXT = 0x8C41;
	int GL_SRGB_ALPHA_EXT = 0x8C42;
	int GL_SRGB8_ALPHA8_EXT = 0x8C43;
	int GL_SLUMINANCE_ALPHA_EXT = 0x8C44;
	int GL_SLUMINANCE8_ALPHA8_EXT = 0x8C45;
	int GL_SLUMINANCE_EXT = 0x8C46;
	int GL_SLUMINANCE8_EXT = 0x8C47;
	int GL_COMPRESSED_SRGB_EXT = 0x8C48;
	int GL_COMPRESSED_SRGB_ALPHA_EXT = 0x8C49;
	int GL_COMPRESSED_SLUMINANCE_EXT = 0x8C4A;
	int GL_COMPRESSED_SLUMINANCE_ALPHA_EXT = 0x8C4B;

	/**
	 Accepted by the &lt;internalformat&gt; parameter of TexImage2D,
	 CopyTexImage2D, and CompressedTexImage2DARB and the &lt;format&gt; parameter
	 of CompressedTexSubImage2DARB.
	 */
	int GL_COMPRESSED_SRGB_S3TC_DXT1_EXT = 0x8C4C;
	int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT1_EXT = 0x8C4D;
	int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT3_EXT = 0x8C4E;
	int GL_COMPRESSED_SRGB_ALPHA_S3TC_DXT5_EXT = 0x8C4F;

}
