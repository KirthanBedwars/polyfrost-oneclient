
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

/**
 * This class is a wrapper around an OpenCL extension function pointer.
 *
 */
final class CLFunctionAddress extends PointerWrapperAbstract {

	CLFunctionAddress(final long pointer) {
		super(pointer);
	}

}