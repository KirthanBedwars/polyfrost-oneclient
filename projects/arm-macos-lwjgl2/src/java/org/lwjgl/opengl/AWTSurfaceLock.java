
package org.lwjgl.opengl;

import java.awt.Canvas;
import java.awt.Component;
import java.applet.Applet;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

import org.lwjgl.LWJGLException;
import org.lwjgl.LWJGLUtil;

/**
 *
 * @version $Revision$
 * $Id$
 */
final class AWTSurfaceLock {

	private static final int	WAIT_DELAY_MILLIS	= 100;

	private final ByteBuffer	lock_buffer;

	private boolean				firstLockSucceeded;

	AWTSurfaceLock() {
		lock_buffer = createHandle();
	}

	private static native ByteBuffer createHandle();

	public ByteBuffer lockAndGetHandle(Canvas component) throws LWJGLException {
		while (!privilegedLockAndInitHandle(component)) {
			LWJGLUtil.log("Could not get drawing surface info, retrying...");
			try {
				Thread.sleep(WAIT_DELAY_MILLIS);
			} catch (InterruptedException e) {
				LWJGLUtil.log("Interrupted while retrying: " + e);
			}
		}

		return lock_buffer;
	}

	private boolean privilegedLockAndInitHandle(final Canvas component) throws LWJGLException {
		// Workaround for Sun JDK bug 4796548 which still exists in java for OS X
		// We need to elevate privileges because of an AWT bug. Please see
		// http://192.18.37.44/forums/index.php?topic=10572 for a discussion.
		// It is only needed on first call, so we avoid it on all subsequent calls
		// due to performance..
        
		if (firstLockSucceeded)
			return lockAndInitHandle(lock_buffer, component);
		else
			try {
				firstLockSucceeded = AccessController.doPrivileged(new PrivilegedExceptionAction<Boolean>() {
					public Boolean run() throws LWJGLException {
						return lockAndInitHandle(lock_buffer, component);
					}
				});
				return firstLockSucceeded;
			} catch (PrivilegedActionException e) {
				throw (LWJGLException) e.getException();
			}
	}

	private static native boolean lockAndInitHandle(ByteBuffer lock_buffer, Canvas component) throws LWJGLException;

	void unlock() throws LWJGLException {
		nUnlock(lock_buffer);
	}

	private static native void nUnlock(ByteBuffer lock_buffer) throws LWJGLException;
}
