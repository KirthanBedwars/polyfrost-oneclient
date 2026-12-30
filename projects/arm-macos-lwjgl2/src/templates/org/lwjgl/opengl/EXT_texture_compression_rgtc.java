
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "EXT", className = "EXTTextureCompressionRGTC")
public interface EXT_texture_compression_rgtc {

	/**
	 * Accepted by the &lt;internalformat&gt; parameter of TexImage2D,
	 * CopyTexImage2D, and CompressedTexImage2D and the &lt;format&gt; parameter
	 * of CompressedTexSubImage2D:
	 */
	int GL_COMPRESSED_RED_RGTC1_EXT = 0x8DBB;
	int GL_COMPRESSED_SIGNED_RED_RGTC1_EXT = 0x8DBC;
	int GL_COMPRESSED_RED_GREEN_RGTC2_EXT = 0x8DBD;
	int GL_COMPRESSED_SIGNED_RED_GREEN_RGTC2_EXT = 0x8DBE;

}