
package org.lwjgl.opengles;

public interface OES_depth_texture {

	/**
	 * Accepted by the &lt;format&gt; parameter of TexImage2D and TexSubImage2D and
	 * &lt;internalFormat&gt; parameter of TexImage2D:
	 */
	int GL_DEPTH_COMPONENT = 0x1902;

	/** Accepted by the &lt;type&gt; parameter of TexImage2D, TexSubImage2D: */
	int GL_UNSIGNED_SHORT = 0x1403,
		GL_UNSIGNED_INT   = 0x1405;

}