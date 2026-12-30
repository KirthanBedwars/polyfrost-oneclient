
package org.lwjgl.opengl;

import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.Toolkit;
import java.awt.Canvas;
import java.security.PrivilegedAction;
import java.security.AccessController;

import org.lwjgl.LWJGLException;
import org.lwjgl.LWJGLUtil;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class WindowsCanvasImplementation implements AWTCanvasImplementation {
	static {
		// Make sure the awt stuff is properly initialised (the jawt library in particular)
		Toolkit.getDefaultToolkit();
		AccessController.doPrivileged(new PrivilegedAction<Object>() {
			public Object run() {
				try {
					System.loadLibrary("jawt");
				} catch (UnsatisfiedLinkError e) {
					/* It is probably already loaded, potentially by a different ClassLoader
					 * so just log the exception and continue
					 */
					LWJGLUtil.log("Failed to load jawt: " + e.getMessage());
				}
				return null;
			}
		});
	}

	public PeerInfo createPeerInfo(Canvas component, PixelFormat pixel_format, ContextAttribs attribs) throws LWJGLException {
		return new WindowsAWTGLCanvasPeerInfo(component, pixel_format);
	}

	/**
	 * Find a proper GraphicsConfiguration from the given GraphicsDevice and PixelFormat.
	 *
	 * @return The GraphicsConfiguration corresponding to a visual that matches the pixel format.
	 */
	public GraphicsConfiguration findConfiguration(GraphicsDevice device, PixelFormat pixel_format) throws LWJGLException {
		/*
		 * It seems like the best way is to simply return null and
		 * use SetPixelFormat in JNI later.
		 */
		return null;
	}
}
