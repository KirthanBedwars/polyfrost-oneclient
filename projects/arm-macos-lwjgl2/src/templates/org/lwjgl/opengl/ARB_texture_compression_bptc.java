
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Alias;
import org.lwjgl.util.generator.Extension;

@Extension(postfix = "ARB", className = "ARBTextureCompressionBPTC")
@Alias("EXT_texture_compression_bptc")
public interface ARB_texture_compression_bptc {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexImage2D, TexImage3D,
	 * CopyTexImage2D, CopyTexImage3D, CompressedTexImage2DARB, and
	 * CompressedTexImage3DARB and the &lt;format&gt; parameter of
	 * CompressedTexSubImage2DARB and CompressedTexSubImage3DARB:
	 */
	int GL_COMPRESSED_RGBA_BPTC_UNORM_ARB = 0x8E8C;
	int GL_COMPRESSED_SRGB_ALPHA_BPTC_UNORM_ARB = 0x8E8D;
	int GL_COMPRESSED_RGB_BPTC_SIGNED_FLOAT_ARB = 0x8E8E;
	int GL_COMPRESSED_RGB_BPTC_UNSIGNED_FLOAT_ARB = 0x8E8F;

}