
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;

@Extension(postfix = "SGIS", className = "SGISTextureLOD")
public interface SGIS_texture_lod {

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameteri, TexParameterf,
     * TexParameteriv, TexParameterfv, GetTexParameteriv, and GetTexParameterfv.
	 */
	int GL_TEXTURE_MIN_LOD_SGIS = 0x813A;
	int GL_TEXTURE_MAX_LOD_SGIS = 0x813B;
	int GL_TEXTURE_BASE_LEVEL_SGIS = 0x813C;
	int GL_TEXTURE_MAX_LEVEL_SGIS = 0x813D;
}