
package org.lwjgl.opencl;

import org.lwjgl.PointerWrapperAbstract;

/**
 * Base class for OpenCL program action notifications.
 *
 */
abstract class CLProgramCallback extends PointerWrapperAbstract {

	private CLContext context;

	protected CLProgramCallback() {
		super(CallbackUtil.getProgramCallback());
	}

	/**
	 * Sets the context that contains the CLPrograms to which we're registered.
	 *
	 * @param context the CLContext object
	 */
	final void setContext(final CLContext context) {
		this.context = context;
	}

	/**
	 * Called from native code.
	 *
	 * @param program_address the CLProgram object pointer
	 */
	private void handleMessage(long program_address) {
		handleMessage(context.getCLProgram(program_address));
	}

	/**
	 * The callback method.
	 *
	 * @param program the CLProgram object affected
	 */
	protected abstract void handleMessage(CLProgram program);

}