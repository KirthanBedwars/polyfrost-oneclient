
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

/**
 * Instances of this class can be used to receive OpenCL printf messages.
 * Different CLContexts should use different CLPrintfCallback instances.
 *
 */
public abstract class CLPrintfCallback extends PointerWrapperAbstract {

	protected CLPrintfCallback() {
		super(CallbackUtil.getPrintfCallback());
	}

	/** The callback method. */
	protected abstract void handleMessage(String data);

}