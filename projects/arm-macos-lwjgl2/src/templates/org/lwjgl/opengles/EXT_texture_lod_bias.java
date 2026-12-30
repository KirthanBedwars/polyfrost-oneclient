
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "EXT", className = "EXTTextureLODBias")
public interface EXT_texture_lod_bias {

	/**
	 * Accepted by the &lt;target&gt; parameters of GetTexEnvfv, GetTexEnviv,
	 * TexEnvi, TexEnvf, Texenviv, and TexEnvfv:
	 */
	int GL_TEXTURE_FILTER_CONTROL_EXT = 0x8500;

	/**
	 * When the &lt;target&gt; parameter of GetTexEnvfv, GetTexEnviv, TexEnvi,
	 * TexEnvf, TexEnviv, and TexEnvfv is TEXTURE_FILTER_CONTROL_EXT, then
	 * the value of &lt;pname&gt; may be:
	 */
	int GL_TEXTURE_LOD_BIAS_EXT = 0x8501;

	/**
	 * Accepted by the &lt;pname&gt; parameters of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev:
	 */
	int GL_MAX_TEXTURE_LOD_BIAS_EXT = 0x84FD;

}