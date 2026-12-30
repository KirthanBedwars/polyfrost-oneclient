
package org.lwjgl.opengles;

import org.lwjgl.LWJGLException;
import org.lwjgl.PointerWrapperAbstract;

import java.nio.IntBuffer;

import static org.lwjgl.opengles.EGL.*;

/** EGLSurface wrapper class. */
public final class EGLSurface extends PointerWrapperAbstract {

	private final EGLDisplay display;
	private final EGLConfig  config;

	private boolean destroyed;

	EGLSurface(final EGLDisplay display, final EGLConfig config, final long pointer) {
		super(pointer);

		if ( !display.isInitialized() )
			throw new IllegalStateException("Invalid EGL display specified.");

		this.display = display;
		this.config = config;
	}

	/**
	 * Returns the EGL display from which this EGL surface was created.
	 *
	 * @return the EGL display
	 */
	public EGLDisplay getDisplay() {
		return display;
	}

	/**
	 * Returns the EGL config associated with this EGL surface.
	 *
	 * @return the EGL config
	 */
	public EGLConfig getConfig() {
		return config;
	}

	private void checkDestroyed() {
		if ( destroyed )
			throw new IllegalStateException("The EGL surface has been destroyed.");
	}

	/** Destroys this EGL surface. */
	public void destroy() throws LWJGLException {
		eglDestroySurface(display, this);
		destroyed = true;
	}

	void setAttribute(int attribute, int value) throws LWJGLException {
		checkDestroyed();
		eglSurfaceAttrib(display, this, attribute, value);
	}

	/**
	 * Returns the value of the specified EGL surface attribute.
	 *
	 * @param attribute the surface attribute
	 *
	 * @return the attribute value
	 */
	public int getAttribute(int attribute) throws LWJGLException {
		checkDestroyed();

		IntBuffer value = APIUtil.getBufferInt();
		eglQuerySurface(display, this, attribute, value);
		return value.get(0);
	}

	public void swapBuffers() throws LWJGLException, PowerManagementEventException {
		checkDestroyed();
		eglSwapBuffers(display, this);
	}

	public boolean equals(final Object obj) {
		if ( obj == null || !(obj instanceof EGLSurface) )
			return false;

		return getPointer() == ((EGLSurface)obj).getPointer();
	}

}