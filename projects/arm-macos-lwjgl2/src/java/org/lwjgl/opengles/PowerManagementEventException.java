
package org.lwjgl.opengles;

/**
 * A PowerManagementEventException exception will be thrown when a call
 * to eglSwapBuffers, eglCopyBuffers or eglMakeCurrent returns EGL_FALSE
 * and the EGL_ERROR generated is EGL_CONTEXT_LOST.
 * <p/>
 * On detection of this error, the application must destroy all contexts.
 * To continue rendering the application must recreate any contexts it
 * requires, and subsequently restore any client API state and objects
 * it wishes to use.
 * <p/>
 * Note that not all implementations can be made to generate power management
 * events, and developers should continue to refer to platform-specific
 * documentation in this area.
 */
public class PowerManagementEventException extends RuntimeException {

	static final long serialVersionUID = -1L;

	public PowerManagementEventException() {
		super();
	}

	public PowerManagementEventException(final String message) {
		super(message);
	}

	public PowerManagementEventException(final String message, final Throwable cause) {
		super(message, cause);
	}

	public PowerManagementEventException(final Throwable cause) {
		super(cause);
	}

}