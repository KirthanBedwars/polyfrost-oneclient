
package org.lwjgl;


/**
 *
 * @version $Revision$
 * $Id$
 */
abstract class DefaultSysImplementation implements SysImplementation {
	public native int getJNIVersion();
	public native int getPointerSize();
	public native void setDebug(boolean debug);

	public long getTimerResolution() {
		return 1000;
	}

	public boolean has64Bit() {
		return false;
	}

	public abstract long getTime();
	public abstract void alert(String title, String message);
	public abstract String getClipboard();
}
