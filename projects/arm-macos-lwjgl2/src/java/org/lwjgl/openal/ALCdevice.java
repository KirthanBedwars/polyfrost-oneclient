
package org.lwjgl.openal;

import java.util.HashMap;
import java.util.Iterator;

/**
 * The ALCdevice class represents a device opened in OpenAL space.
 *
 * ALC introduces the notion of a Device. A Device can be, depending on the
 * implementation, a hardware device, or a daemon/OS service/actual server. This
 * mechanism also permits different drivers (and hardware) to coexist within the same
 * system, as well as allowing several applications to share system resources for audio,
 * including a single hardware output device. The details are left to the implementation,
 * which has to map the available backends to unique device specifiers.
 *
 * @version $Revision$
 * $Id$
 */
public final class ALCdevice {

    /** Address of actual device */
    final long device;

    /** Whether this device is valid */
    private boolean valid;

	/** List of contexts belonging to the device */
	private final HashMap<Long, ALCcontext> contexts = new HashMap<Long, ALCcontext>();

    /**
     * Creates a new instance of ALCdevice
     *
     * @param device address of actual device
     */
    ALCdevice(long device) {
        this.device = device;
        this.valid = true;
    }

    /*
     * @see java.lang.Object#equals(java.lang.Object)
     */
	public boolean equals(Object device) {
		if(device instanceof ALCdevice) {
			return ((ALCdevice)device).device == this.device;
		}
		return super.equals(device);
	}

	/**
	 * Adds a context to the device
	 *
	 * @param context context to add to the list of contexts for this device
	 */
	void addContext(ALCcontext context) {
		synchronized (contexts) {
			contexts.put(context.context, context);
		}
	}

	/**
	 * Remove context associated with device
	 *
	 * @param context Context to disassociate with device
	 */
	void removeContext(ALCcontext context) {
		synchronized (contexts) {
			contexts.remove(context.context);
		}
	}

	/**
	 * Marks this device and all of its contexts invalid
	 */
	void setInvalid() {
		valid = false;
		synchronized (contexts) {
			for ( ALCcontext context : contexts.values() )
				context.setInvalid();
		}
		contexts.clear();
	}

	/**
	 * @return true if this device is still valid
	 */
	public boolean isValid() {
		return valid;
	}
}
