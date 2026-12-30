
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

/**
 * Base class for all OpenCL objects.
 *
 */
abstract class CLObject extends PointerWrapperAbstract {

	protected CLObject(final long pointer) {
		super(pointer);
	}

	final long getPointerUnsafe() {
		return pointer;
	}

}