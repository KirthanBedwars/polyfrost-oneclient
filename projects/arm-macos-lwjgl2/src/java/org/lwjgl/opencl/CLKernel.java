
package org.lwjgl.opencl;

/**
 * This class is a wrapper around a cl_kernel pointer.
 *
 */
public final class CLKernel extends CLObjectChild<CLProgram> {

	private static final CLKernelUtil util = (CLKernelUtil)CLPlatform.getInfoUtilInstance(CLKernel.class, "CL_KERNEL_UTIL");

	CLKernel(final long pointer, final CLProgram program) {
		super(pointer, program);
		if ( isValid() )
			program.getCLKernelRegistry().registerObject(this);
	}

	// ---------------[ UTILITY METHODS ]---------------

	// clSetKernelArg methods

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * byte value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final byte value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * byte value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final short value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * int value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final int value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * long value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final long value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * float value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final float value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * double value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final double value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets a kernel argument at the specified index to the specified
	 * pointer value.
	 *
	 * @param index the argument index
	 * @param value the argument value
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArg(final int index, final CLObject value) {
		util.setArg(this, index, value);
		return this;
	}

	/**
	 * Sets the size of a __local kernel argument at the specified index.
	 *
	 * @param index the argument index
	 * @param size  the argument size
	 *
	 * @return this CLKernel object
	 */
	public CLKernel setArgSize(final int index, final long size) {
		util.setArgSize(this, index, size);
		return this;
	}

	// clGetKernelInfo methods

	/**
	 * Returns the String value of the specified parameter.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter value
	 */
	public String getInfoString(final int param_name) {
		return util.getInfoString(this, param_name);
	}

	/**
	 * Returns the integer value of the specified parameter.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter value
	 */
	public int getInfoInt(final int param_name) {
		return util.getInfoInt(this, param_name);
	}

	// clGetKernelWorkGroupInfo methods

	/**
	 * Returns the size_t value of the specified parameter.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter value
	 */
	public long getWorkGroupInfoSize(final CLDevice device, int param_name) {
		return util.getWorkGroupInfoSize(this, device, param_name);
	}

	/**
	 * Returns an array of size_t values of the specified parameter.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter values
	 */
	public long[] getWorkGroupInfoSizeArray(final CLDevice device, int param_name) {
		return util.getWorkGroupInfoSizeArray(this, device, param_name);
	}

	/**
	 * Returns the long value of the specified parameter. Can be used
	 * for both cl_ulong and cl_bitfield parameters.
	 *
	 * @param param_name the parameter
	 *
	 * @return the parameter value
	 */
	public long getWorkGroupInfoLong(final CLDevice device, int param_name) {
		return util.getWorkGroupInfoLong(this, device, param_name);
	}

	/** CLKernel utility methods interface. */
	interface CLKernelUtil extends InfoUtil<CLKernel> {

		void setArg(CLKernel kernel, int index, byte value);

		void setArg(CLKernel kernel, int index, short value);

		void setArg(CLKernel kernel, int index, int value);

		void setArg(CLKernel kernel, int index, long value);

		void setArg(CLKernel kernel, int index, float value);

		void setArg(CLKernel kernel, int index, double value);

		void setArg(CLKernel kernel, int index, CLObject pointer);

		void setArgSize(CLKernel kernel, int index, long size);

		long getWorkGroupInfoSize(CLKernel kernel, CLDevice device, int param_name);

		long[] getWorkGroupInfoSizeArray(CLKernel kernel, CLDevice device, int param_name);

		long getWorkGroupInfoLong(CLKernel kernel, CLDevice device, int param_name);

	}

	// -------[ IMPLEMENTATION STUFF BELOW ]-------

	int release() {
		try {
			return super.release();
		} finally {
			if ( !isValid() )
				getParent().getCLKernelRegistry().unregisterObject(this);
		}
	}

}