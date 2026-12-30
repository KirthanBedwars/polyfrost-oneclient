
package org.lwjgl.opencl;

import org.lwjgl.PointerBuffer;

/**
 * This class is a wrapper around a cl_command_queue pointer.
 *
 */
public final class CLCommandQueue extends CLObjectChild<CLContext> {

	private static final InfoUtil<CLCommandQueue> util = CLPlatform.getInfoUtilInstance(CLCommandQueue.class, "CL_COMMAND_QUEUE_UTIL");

	private final CLDevice device;

	private final CLObjectRegistry<CLEvent> clEvents;

	CLCommandQueue(final long pointer, final CLContext context, final CLDevice device) {
		super(pointer, context);
		if ( isValid() ) {
			this.device = device;
			this.clEvents = new CLObjectRegistry<CLEvent>();
			context.getCLCommandQueueRegistry().registerObject(this);
		} else {
			this.device = null;
			this.clEvents = null;
		}
	}

	public CLDevice getCLDevice() {
		return device;
	}

	/**
	 * Returns a CLEvent associated with this command-queue.
	 *
	 * @param id the event object id
	 *
	 * @return the CLEvent object
	 */
	public CLEvent getCLEvent(final long id) {
		return clEvents.getObject(id);
	}

	// ---------------[ UTILITY METHODS ]---------------

	/**
	 * Returns the integer value of the specified parameter.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter value
	 */
	public int getInfoInt(int param_name) {
		return util.getInfoInt(this, param_name);
	}

	// -------[ IMPLEMENTATION STUFF BELOW ]-------

	CLObjectRegistry<CLEvent> getCLEventRegistry() { return clEvents; }

	/**
	 * Called from OpenCL methods that generate CLEvents.
	 *
	 * @param event a buffer containing a CLEvent pointer.
	 */
	void registerCLEvent(final PointerBuffer event) {
		if ( event != null )
			new CLEvent(event.get(event.position()), this);
	}

	int release() {
		try {
			return super.release();
		} finally {
			if ( !isValid() )
				getParent().getCLCommandQueueRegistry().unregisterObject(this);
		}
	}

}