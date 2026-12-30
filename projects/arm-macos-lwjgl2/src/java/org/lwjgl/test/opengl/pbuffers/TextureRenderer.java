
package org.lwjgl.test.opengl.pbuffers;

import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Pbuffer;

/**
 * Implementations of this class should create a pbuffer and implement "render-to-texture" accordingly.
 */
abstract class TextureRenderer {

	protected final int width;
	protected final int height;
	private final int texID;

	protected Pbuffer pbuffer;

	protected TextureRenderer(final int width, final int height, final int texID) {
		this.width = width;
		this.height = height;
		this.texID = texID;

		try {
			pbuffer = init(width, height, texID);
		} catch (LWJGLException e) {
			e.printStackTrace();
			System.exit(-1);
		}
	}

	/**
	 * Create and initialize the pbuffer.
	 *
	 * @param width
	 * @param height
	 * @param texID
	 * @return
	 * @throws LWJGLException
	 */
	protected abstract Pbuffer init(int width, int height, int texID) throws LWJGLException;

	/**
	 * This will be called before rendering to the renderer. Implementations should setup the pbuffer context as necessary.
	 */
	void enable() {
		try {
			if ( pbuffer.isBufferLost() ) {
				System.out.println("Buffer contents lost - recreating the pbuffer");
				pbuffer.destroy();
				pbuffer = init(width, height, texID);
			}

			pbuffer.makeCurrent();
		} catch (LWJGLException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * Implementations should update the texture contents here.
	 */
	abstract void updateTexture();

	/**
	 * Clean-up resources held by the renderer
	 */
	final void destroy() {
		pbuffer.destroy();
	}

}