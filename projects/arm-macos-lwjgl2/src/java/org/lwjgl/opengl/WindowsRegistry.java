
package org.lwjgl.opengl;

/**
 * This is an interface to the windows registry
 */

import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;

final class WindowsRegistry {
	static final int HKEY_CLASSES_ROOT = 1;
	static final int HKEY_CURRENT_USER = 2;
	static final int HKEY_LOCAL_MACHINE = 3;
	static final int HKEY_USERS = 4;

	static {
		Sys.initialize();
	}

	/**
	 * Query the registry value specified by the root key, subkey, value tuple
	 */
	static String queryRegistrationKey(int root_key, String subkey, String value) throws LWJGLException {
		switch (root_key) {
			case HKEY_CLASSES_ROOT:
			case HKEY_CURRENT_USER:
			case HKEY_LOCAL_MACHINE:
			case HKEY_USERS:
				break;
			default:
				throw new IllegalArgumentException("Invalid enum: " + root_key);
		}
		return nQueryRegistrationKey(root_key, subkey, value);
	}

	private static native String nQueryRegistrationKey(int root_key, String subkey, String value) throws LWJGLException;
}
