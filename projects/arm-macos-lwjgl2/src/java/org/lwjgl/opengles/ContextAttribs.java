
package org.lwjgl.opengles;

import org.lwjgl.BufferUtils;

import java.nio.IntBuffer;

import static org.lwjgl.opengles.EGL.*;

/**
 * This class represents the context attributes passed to EGL's eglCreateContext.
 * The only attribute allowed is EGL_CONTEXT_CLIENT_VERSION and it must be 2 or 3 (LWJGL does not support GLES 1.x).
 */
public final class ContextAttribs {

	private int version;

	public ContextAttribs() {
		this(2);
	}

	public ContextAttribs(final int version) {
		if ( 3 < version )
			throw new IllegalArgumentException("Invalid OpenGL ES version specified: " + version);

		this.version = version;
	}

	private ContextAttribs(final ContextAttribs attribs) {
		this.version = attribs.version;
	}

	public int getVersion() {
		return version;
	}

	public IntBuffer getAttribList() {
		int attribCount = 1;

		final IntBuffer attribs = BufferUtils.createIntBuffer((attribCount * 2) + 1);

		attribs.put(EGL_CONTEXT_CLIENT_VERSION).put(version);

		attribs.put(EGL_NONE);
		attribs.rewind();
		return attribs;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder(32);

		sb.append("ContextAttribs:");
		sb.append(" Version=").append(version);

		return sb.toString();
	}

}