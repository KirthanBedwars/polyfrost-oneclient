
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

/**
 * Instances of this class can be used to receive OpenCL memory object destruction notifications.
 *
 */
public abstract class CLMemObjectDestructorCallback extends PointerWrapperAbstract {

	protected CLMemObjectDestructorCallback() {
		super(CallbackUtil.getMemObjectDestructorCallback());
	}

	/**
	 * The callback method.
	 *
	 * @param memobj id of the CLMem object that was destroyed
	 */
	protected abstract void handleMessage(long memobj);

}