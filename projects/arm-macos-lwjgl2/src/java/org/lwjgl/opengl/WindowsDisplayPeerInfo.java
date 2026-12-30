
package org.lwjgl.opengl;

import java.nio.ByteBuffer;

import org.lwjgl.LWJGLException;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class WindowsDisplayPeerInfo extends WindowsPeerInfo {

	final boolean egl;

	WindowsDisplayPeerInfo(boolean egl) throws LWJGLException {
		this.egl = egl;

		if ( egl)
			org.lwjgl.opengles.GLContext.loadOpenGLLibrary();
		else
			GLContext.loadOpenGLLibrary();
	}

	void initDC(long hwnd, long hdc) throws LWJGLException {
		nInitDC(getHandle(), hwnd, hdc);
	}
	private static native void nInitDC(ByteBuffer peer_info_handle, long hwnd, long hdc);

	protected void doLockAndInitHandle() throws LWJGLException {
		// NO-OP
	}

	protected void doUnlock() throws LWJGLException {
		// NO-OP
	}

	public void destroy() {
		super.destroy();

		if ( egl )
			org.lwjgl.opengles.GLContext.unloadOpenGLLibrary();
		else
			GLContext.unloadOpenGLLibrary();
	}
}
