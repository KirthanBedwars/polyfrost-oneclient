
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "EXT", className = "EXTTextureCompressionDXT1")
public interface EXT_texture_compression_dxt1 {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of CompressedTexImage2D
	 * and the &lt;format&gt; parameter of CompressedTexSubImage2D:
	 */
	int GL_COMPRESSED_RGB_S3TC_DXT1_EXT  = 0x83F0,
		GL_COMPRESSED_RGBA_S3TC_DXT1_EXT = 0x83F1;

}