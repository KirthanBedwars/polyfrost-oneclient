
package org.lwjgl.opengl;

import java.nio.ByteBuffer;

import org.lwjgl.LWJGLException;

import java.awt.Canvas;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class WindowsAWTGLCanvasPeerInfo extends WindowsPeerInfo {
	private final Canvas component;
	private final AWTSurfaceLock awt_surface = new AWTSurfaceLock();
	private final PixelFormat pixel_format;
	private boolean has_pixel_format;

	WindowsAWTGLCanvasPeerInfo(Canvas component, PixelFormat pixel_format) {
		this.component = component;
		this.pixel_format = pixel_format;
	}

	protected void doLockAndInitHandle() throws LWJGLException {
		nInitHandle(awt_surface.lockAndGetHandle(component), getHandle());
		if (!has_pixel_format && pixel_format != null) {
			// If we haven't applied a pixel format yet, do it now
			int format = choosePixelFormat(getHdc(), component.getX(), component.getY(), pixel_format, null, true, true, false, true);
			setPixelFormat(getHdc(), format);
			has_pixel_format = true;
		}
	}
	private static native void nInitHandle(ByteBuffer surface_buffer, ByteBuffer peer_info_handle) throws LWJGLException;

	protected void doUnlock() throws LWJGLException {
		awt_surface.unlock();
	}
}
