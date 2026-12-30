
package org.lwjgl.opengl;

import java.nio.ByteBuffer;

/**
 *
 * @version $Revision$
 * $Id$
 */
abstract class LinuxPeerInfo extends PeerInfo {
	LinuxPeerInfo() {
		super(createHandle());
	}
	private static native ByteBuffer createHandle();

	public final long getDisplay() {
		return nGetDisplay(getHandle());
	}
	private static native long nGetDisplay(ByteBuffer handle);

	public final long getDrawable() {
		return nGetDrawable(getHandle());
	}
	private static native long nGetDrawable(ByteBuffer handle);
}
