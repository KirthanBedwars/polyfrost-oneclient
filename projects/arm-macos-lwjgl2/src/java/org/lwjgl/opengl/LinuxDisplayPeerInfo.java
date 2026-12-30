
package org.lwjgl.opengl;

import java.nio.ByteBuffer;

import org.lwjgl.LWJGLException;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class LinuxDisplayPeerInfo extends LinuxPeerInfo {

	final boolean egl;

	LinuxDisplayPeerInfo() throws LWJGLException {
		egl = true;
		org.lwjgl.opengles.GLContext.loadOpenGLLibrary();
	}

	LinuxDisplayPeerInfo(PixelFormat pixel_format) throws LWJGLException {
		egl = false;
		LinuxDisplay.lockAWT();
		try {
			GLContext.loadOpenGLLibrary();
			try {
				LinuxDisplay.incDisplay();
				try {
					initDefaultPeerInfo(LinuxDisplay.getDisplay(), LinuxDisplay.getDefaultScreen(), getHandle(), pixel_format);
				} catch (LWJGLException e) {
					LinuxDisplay.decDisplay();
					throw e;
				}
			} catch (LWJGLException e) {
				GLContext.unloadOpenGLLibrary();
				throw e;
			}
		} finally {
			LinuxDisplay.unlockAWT();
		}
	}
	private static native void initDefaultPeerInfo(long display, int screen, ByteBuffer peer_info_handle, PixelFormat pixel_format) throws LWJGLException;

	protected void doLockAndInitHandle() throws LWJGLException {
		LinuxDisplay.lockAWT();
		try {
			initDrawable(LinuxDisplay.getWindow(), getHandle());
		} finally {
			LinuxDisplay.unlockAWT();
		}
	}
	private static native void initDrawable(long window, ByteBuffer peer_info_handle);

	protected void doUnlock() throws LWJGLException {
		// NO-OP
	}

	public void destroy() {
		super.destroy();

		if ( egl )
			org.lwjgl.opengles.GLContext.unloadOpenGLLibrary();
		else {
			LinuxDisplay.lockAWT();
			LinuxDisplay.decDisplay();
			GLContext.unloadOpenGLLibrary();
			LinuxDisplay.unlockAWT();
		}
	}
}
