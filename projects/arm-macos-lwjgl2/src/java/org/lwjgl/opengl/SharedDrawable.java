
package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;

/**
 */

/**
 * A Drawable implementation that shares its context with another Drawable. This is useful
 * for background loading of resources. See org.lwjgl.test.opengl.multithread.BackgroundLoad
 * for an example.
 *
 */
public final class SharedDrawable extends DrawableGL {

	public SharedDrawable(final Drawable drawable) throws LWJGLException {
		this.context = (ContextGL)((DrawableLWJGL)drawable).createSharedContext();
	}

	public ContextGL createSharedContext() {
		throw new UnsupportedOperationException();
	}

}
