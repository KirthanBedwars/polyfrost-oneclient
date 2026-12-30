
package org.lwjgl.opengles;

import org.lwjgl.LWJGLException;
import org.lwjgl.PointerWrapperAbstract;

import java.nio.IntBuffer;

import static org.lwjgl.opengles.EGL.*;

/** EGLContext wrapper class. */
public final class EGLContext extends PointerWrapperAbstract {

	private       EGLDisplay display;
	private final EGLConfig  config;

	private boolean destroyed;

	EGLContext(final EGLDisplay display, final EGLConfig config, final long pointer) {
		super(pointer);

		if ( !display.isInitialized() )
			throw new IllegalStateException("Invalid EGL display specified.");

		if ( config.getDisplay() != display )
			throw new IllegalStateException("Invalid EGL config specified.");

		this.display = display;
		this.config = config;
	}

	public void setDisplay(EGLDisplay display) {
		this.display = display;
	}

	EGLDisplay getDisplay() {
		return display;
	}

	EGLConfig getConfig() {
		return config;
	}

	private void checkDestroyed() {
		if ( destroyed )
			throw new IllegalStateException("The EGL surface has been destroyed.");
	}

	public void destroy() throws LWJGLException {
		eglDestroyContext(display, this);
		destroyed = true;
	}

	/**
	 * Returns the value of the specified EGL context attribute.
	 *
	 * @param attribute the context attribute
	 *
	 * @return the attribute value
	 */
	int getAttribute(final int attribute) throws LWJGLException {
			checkDestroyed();

			IntBuffer value = APIUtil.getBufferInt();
			eglQueryContext(display, this, attribute, value);
			return value.get(0);
	}

	public void makeCurrent(final EGLSurface surface) throws LWJGLException, PowerManagementEventException {
		makeCurrent(surface, surface);
	}

	public void makeCurrent(final EGLSurface draw, final EGLSurface read) throws LWJGLException, PowerManagementEventException {
		eglMakeCurrent(display, draw, read, this);
	}

	public boolean equals(final Object obj) {
		if ( obj == null || !(obj instanceof EGLContext) )
			return false;

		return getPointer() == ((EGLContext)obj).getPointer();
	}

}