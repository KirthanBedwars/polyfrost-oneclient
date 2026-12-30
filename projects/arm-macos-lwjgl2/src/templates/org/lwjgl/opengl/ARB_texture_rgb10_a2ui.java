
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "ARB", className = "ARBTextureRGB10_A2UI")
public interface ARB_texture_rgb10_a2ui {

	/**
	 * Accepted by the &lt;internalFormat&gt; parameter of TexImage1D, TexImage2D,
	 * TexImage3D, CopyTexImage1D, CopyTexImage2D, RenderbufferStorage and
	 * RenderbufferStorageMultisample:
	 */
	int GL_RGB10_A2UI = 0x906F;

}