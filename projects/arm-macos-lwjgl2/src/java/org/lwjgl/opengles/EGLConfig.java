
package org.lwjgl.opengles;

import org.lwjgl.LWJGLException;
import org.lwjgl.PointerWrapperAbstract;

import static org.lwjgl.opengles.EGL.*;

/** EGLConfig wrapper class. */
public final class EGLConfig extends PointerWrapperAbstract {

	private final EGLDisplay display;

	private final int configID;

	EGLConfig(final EGLDisplay display, final long pointer) throws LWJGLException {
		super(pointer);

		this.display = display;
		this.configID = getAttribute(EGL_CONFIG_ID);
	}

	/**
	 * Returns the EGL display from which this EGL config was retrieved.
	 *
	 * @return the EGL display
	 */
	public EGLDisplay getDisplay() {
			return display;
	}

	/**
	 * Returns the EGL_CONFIG_ID attribute of this EGLConfig.
	 *
	 * @return the EGL_CONFIG_ID
	 */
	public int getConfigID() {
			return configID;
	}

	/**
	 * Returns the value of the specified EGL config attribute.
	 *
	 * @param attribute the attribute
	 *
	 * @return the attribute value
	 */
	public int getAttribute(final int attribute) throws LWJGLException {
			return eglGetConfigAttrib(display, this, attribute);
	}

	public boolean equals(final Object obj) {
		if ( obj == null || !(obj instanceof EGLConfig) )
			return false;

		return getPointer() == ((EGLConfig)obj).getPointer();
	}

	public String toString() {
		final StringBuilder sb = new StringBuilder(512);

		sb.append("EGLConfig (").append(configID).append(")");
		sb.append("\n------------");

		try {
			sb.append("\nEGL_LEVEL").append(": ").append(getAttribute(EGL_LEVEL));
			sb.append("\nEGL_RENDERABLE_TYPE").append(": ").append(Integer.toBinaryString(getAttribute(EGL_RENDERABLE_TYPE)));
			sb.append("\nEGL_NATIVE_RENDERABLE").append(": ").append(getAttribute(EGL_NATIVE_RENDERABLE) == EGL_TRUE);
			sb.append("\nEGL_SURFACE_TYPE").append(": ").append(Integer.toBinaryString(getAttribute(EGL_SURFACE_TYPE)));
		} catch (LWJGLException e) {
		}

		final PixelFormat.Attrib[] attribEnums = PixelFormat.Attrib.values();
		for ( PixelFormat.Attrib attribEnum : attribEnums ) {
			if ( attribEnum.isSurfaceAttrib() )
				continue;

			try {
				final int attrib = getAttribute(attribEnum.getEGLAttrib());
				sb.append("\nEGL_").append(attribEnum.name()).append(": ").append(attrib);
			} catch (LWJGLException e) {
				//System.out.println("Failed to retrieve: " + attribEnum.name());
				// Ignore, can happen when querying unsupported attributes (e.g. extension ones)
			}
		}

		return sb.toString();
	}

}