
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Extension;

@Extension(postfix = "OES", className = "OESRGB8RGBA8")
public interface OES_rgb8_rgba8 {

	/** Accepted by the &lt;internalformat&gt; parameter of RenderbufferStorageOES: */
	int GL_RGB8_OES  = 0x8051,
		GL_RGBA8_OES = 0x8058;

}