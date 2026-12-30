
package org.lwjgl.opengl;

public interface ATI_texture_env_combine3 {

	/**
	 * Accepted by the &lt;params&gt; parameter of TexEnvf, TexEnvi, TexEnvfv,
	 * and TexEnviv when the &lt;pname&gt; parameter value is COMBINE_RGB_ARB
	 * or COMBINE_ALPHA_ARB
	 */
	int GL_MODULATE_ADD_ATI = 0x8744;
	int GL_MODULATE_SIGNED_ADD_ATI = 0x8745;
	int GL_MODULATE_SUBTRACT_ATI = 0x8746;

}