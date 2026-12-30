

package org.lwjgl.opencl.api;

/**
 * Simple filter interface.
 *
 */
public interface Filter<T> {

	/**
	 * Returns true if the specified object passes the filter.
	 *
	 * @param object the object to test
	 *
	 * @return true if the object is accepted
	 */
	boolean accept(T object);

}