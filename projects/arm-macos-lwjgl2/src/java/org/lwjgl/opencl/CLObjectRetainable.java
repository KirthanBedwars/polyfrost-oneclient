
package org.lwjgl.opencl;

/**
 * Base class for all retainable OpenCL objects.
 *
 */
abstract class CLObjectRetainable extends CLObject {

	private int refCount;

	protected CLObjectRetainable(final long pointer) {
		super(pointer);

		if ( super.isValid() )
			this.refCount = 1;
	}

	public final int getReferenceCount() {
		return refCount;
	}

	public final boolean isValid() {
		return refCount > 0;
	}

	int retain() {
		checkValid();
		//System.out.println(getClass().getSimpleName() + " REF COUNT: " + pointer + " - " + (refCount + 1));
		return ++refCount;
	}

	int release() {
		checkValid();
		//System.out.println(getClass().getSimpleName() + " REF COUNT: " + pointer + " - " + (refCount - 1));
		return --refCount;
	}

}