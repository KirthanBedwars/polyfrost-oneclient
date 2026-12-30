
package org.lwjgl.opencl.api;

import org.lwjgl.PointerBuffer;

/**
 * Simple container for cl_buffer_region struct values.
 *
 */
public final class CLBufferRegion {

	/** The cl_buffer_region struct size in bytes. */
	public static final int STRUCT_SIZE = 2 * PointerBuffer.getPointerSize();

	private final int origin;
	private final int size;

	public CLBufferRegion(final int origin, final int size) {
		this.origin = origin;
		this.size = size;
	}

	public int getOrigin() {
		return origin;
	}

	public int getSize() {
		return size;
	}

}