
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;

public interface SGIS_generate_mipmap {

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameteri, TexParameterf,
	 * TexParameteriv, TexParameterfv, GetTexParameteriv, and GetTexParameterfv.
	 */
	int GL_GENERATE_MIPMAP_SGIS = 0x8191;

	/**
	 * Accepted by the &lt;target&gt; parameter of Hint, and by the <pname>
	 * parameter of GetBooleanv, GetIntegerv, GetFloatv, and GetDoublev.
	 */
	int GL_GENERATE_MIPMAP_HINT_SGIS = 0x8192;

}