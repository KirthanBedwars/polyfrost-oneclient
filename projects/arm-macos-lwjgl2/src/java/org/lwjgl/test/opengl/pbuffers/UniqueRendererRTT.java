
package org.lwjgl.test.opengl.pbuffers;

import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.Pbuffer;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.opengl.RenderTexture;

import static org.lwjgl.opengl.GL11.*;

final class UniqueRendererRTT extends TextureRenderer {

	UniqueRendererRTT(final int width, final int height, final int texID) {
		super(width, height, texID);
	}

	// Initialize texture renderer
	protected Pbuffer init(final int width, final int height, final int texID) {
		Pbuffer pbuffer = null;

		try {
			final RenderTexture rt = new RenderTexture(true, false, false, false, RenderTexture.RENDER_TEXTURE_2D, 0);
			pbuffer = new Pbuffer(width, height, new PixelFormat(16, 0, 0, 0, 0), rt, null);

			// Initialise state of the pbuffer context.
			pbuffer.makeCurrent();

			PbufferTest.initGLState(width, height, 0.5f);
			glBindTexture(GL_TEXTURE_2D, texID);

			Display.makeCurrent();
		} catch (LWJGLException e) {
			e.printStackTrace();
			System.exit(-1);
		}

		return pbuffer;
	}

	void enable() {
		super.enable();

		// Put the renderer contents to the texture
		pbuffer.releaseTexImage(Pbuffer.FRONT_LEFT_BUFFER);
	}

	void updateTexture() {
		// Bind the texture after rendering.
		pbuffer.bindTexImage(Pbuffer.FRONT_LEFT_BUFFER);
	}

}
