
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "EXT", className = "EXTTextureCompressionLATC")
public interface EXT_texture_compression_latc {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexImage2D,
	 * CopyTexImage2D, and CompressedTexImage2D and the &lt;format&gt; parameter
	 * of CompressedTexSubImage2D:
	 */
	int GL_COMPRESSED_LUMINANCE_LATC1_EXT              = 0x8C70,
		GL_COMPRESSED_SIGNED_LUMINANCE_LATC1_EXT       = 0x8C71,
		GL_COMPRESSED_LUMINANCE_ALPHA_LATC2_EXT        = 0x8C72,
		GL_COMPRESSED_SIGNED_LUMINANCE_ALPHA_LATC2_EXT = 0x8C73;

}
