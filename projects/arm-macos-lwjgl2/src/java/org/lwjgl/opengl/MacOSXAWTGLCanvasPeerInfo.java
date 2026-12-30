
package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;

import java.awt.Canvas;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class MacOSXAWTGLCanvasPeerInfo extends MacOSXCanvasPeerInfo {
	private final Canvas component;

	MacOSXAWTGLCanvasPeerInfo(Canvas component, PixelFormat pixel_format, ContextAttribs attribs, boolean support_pbuffer) throws LWJGLException {
		super(pixel_format, attribs, support_pbuffer);
		this.component = component;
	}

	protected void doLockAndInitHandle() throws LWJGLException {
		initHandle(component);
	}
}
