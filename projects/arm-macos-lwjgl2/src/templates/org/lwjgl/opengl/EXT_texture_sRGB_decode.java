
package org.lwjgl.opengl;

public interface EXT_texture_sRGB_decode {

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameterf, TexParameteri,
	 * GetTexParameterfv, GetTexParameteriv, SamplerParameteri,
	 * SamplerParameterf, SamplerParameteriv, SamplerParameterfv,
	 * SamplerParameterIiv, SamplerParameterIuiv, GetSamplerParameteriv,
	 * GetSamplerParameterfv, GetSamplerParameterIiv, and GetSamplerParameterIuiv:
	 */
	int GL_TEXTURE_SRGB_DECODE_EXT = 0x8A48;

	/**
	 * Accepted by the &lt;enum&gt; parameter of TexParameterf, TexParameteri,
	 * SamplerParameteri, SamplerParameterf, SamplerParameteriv, SamplerParameterfv,
	 * SamplerParameterIiv and SamplerParameterIuiv:
	 */
	int GL_DECODE_EXT = 0x8A49,
		GL_SKIP_DECODE_EXT = 0x8A4A;

}