
package org.lwjgl.input;

import org.lwjgl.opengl.InputImplementation;
import org.lwjgl.opengl.Display;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.security.PrivilegedActionException;

/**
 * This class contains utilities for accessing the org.lwjgl.opengl
 * package through (privileged) reflection.
 */
final class OpenGLPackageAccess {
	static final Object global_lock;

	static {
		try {
			global_lock = AccessController.doPrivileged(new PrivilegedExceptionAction<Object>() {
				public Object run() throws Exception {
					Field lock_field = Class.forName("org.lwjgl.opengl.GlobalLock").getDeclaredField("lock");
					lock_field.setAccessible(true);
					return lock_field.get(null);
				}
			});
		} catch (PrivilegedActionException e) {
			throw new Error(e);
		}
	}

	static InputImplementation createImplementation() {
		/* Use reflection since we can't make Display.getImplementation
		 * public
		 */
		try {
			return AccessController.doPrivileged(new PrivilegedExceptionAction<InputImplementation>() {
				public InputImplementation run() throws Exception {
					Method getImplementation_method = Display.class.getDeclaredMethod("getImplementation");
					getImplementation_method.setAccessible(true);
					return (InputImplementation)getImplementation_method.invoke(null);
				}
			});
		} catch (PrivilegedActionException e) {
			throw new Error(e);
		}
	}
}
