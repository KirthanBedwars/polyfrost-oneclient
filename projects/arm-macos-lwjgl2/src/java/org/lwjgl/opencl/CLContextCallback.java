
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

import java.nio.ByteBuffer;

/**
 * Instances of this class can be used to receive OpenCL context error notifications.
 *
 */
public abstract class CLContextCallback extends PointerWrapperAbstract {

	private final boolean custom;

	protected CLContextCallback() {
		super(CallbackUtil.getContextCallback());
		custom = false;
	}

	/**
	 * This constructor allows non-LWJGL implementations.
	 *
	 * @param pointer
	 */
	protected CLContextCallback(final long pointer) {
		super(pointer);

		if ( pointer == 0 )
			throw new RuntimeException("Invalid callback function pointer specified.");

		custom = true;
	}

	final boolean isCustom() {
		return custom;
	}

	/**
	 * The callback method.
	 *
	 * @param errinfo      the error description
	 * @param private_info optional error data (may be null)
	 */
	protected abstract void handleMessage(String errinfo, ByteBuffer private_info);

}