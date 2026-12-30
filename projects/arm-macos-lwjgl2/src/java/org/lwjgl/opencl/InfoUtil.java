
package org.lwjgl.opencl;

/**
 * Base interface for information utility classes.
 *
 */
interface InfoUtil<T extends CLObject> {

	int getInfoInt(final T object, final int param_name);

	long getInfoSize(final T object, final int param_name);

	long[] getInfoSizeArray(final T object, final int param_name);

	long getInfoLong(final T object, final int param_name);

	String getInfoString(final T object, final int param_name);

}