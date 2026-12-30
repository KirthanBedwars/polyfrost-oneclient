
package org.lwjgl.opengl;

import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.Canvas;

import org.lwjgl.LWJGLException;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class MacOSXCanvasImplementation implements AWTCanvasImplementation {
	public PeerInfo createPeerInfo(Canvas component, PixelFormat pixel_format, ContextAttribs attribs) throws LWJGLException {
		try {
			return new MacOSXAWTGLCanvasPeerInfo(component, pixel_format, attribs, true);
		} catch (LWJGLException e) {
			return new MacOSXAWTGLCanvasPeerInfo(component, pixel_format, attribs, false);
		}
	}

	/**
	 * Find a proper GraphicsConfiguration from the given GraphicsDevice and PixelFormat.
	 *
	 * @return The GraphicsConfiguration corresponding to a visual that matches the pixel format.
	 */
	public GraphicsConfiguration findConfiguration(GraphicsDevice device, PixelFormat pixel_format) throws LWJGLException {
		/*
		 * It seems like the best way is to simply return null
		 */
		return null;
	}
}
