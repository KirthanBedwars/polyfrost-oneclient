
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "EXT", className = "EXTTextureCompressionS3TC")
public interface EXT_texture_compression_s3tc {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexImage2D, CopyTexImage2D,
	 * and CompressedTexImage2D and the &lt;format&gt; parameter of
	 * CompressedTexSubImage2D:
	 */
	int GL_COMPRESSED_RGB_S3TC_DXT1_EXT  = 0x83F0,
		GL_COMPRESSED_RGBA_S3TC_DXT1_EXT = 0x83F1,
		GL_COMPRESSED_RGBA_S3TC_DXT3_EXT = 0x83F2,
		GL_COMPRESSED_RGBA_S3TC_DXT5_EXT = 0x83F3;

}