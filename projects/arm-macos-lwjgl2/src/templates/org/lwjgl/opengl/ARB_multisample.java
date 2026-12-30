
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLclampf;

public interface ARB_multisample {

	int GL_MULTISAMPLE_ARB = 0x809D;
	int GL_SAMPLE_ALPHA_TO_COVERAGE_ARB = 0x809E;
	int GL_SAMPLE_ALPHA_TO_ONE_ARB = 0x809F;
	int GL_SAMPLE_COVERAGE_ARB = 0x80A0;
	int GL_SAMPLE_BUFFERS_ARB = 0x80A8;
	int GL_SAMPLES_ARB = 0x80A9;
	int GL_SAMPLE_COVERAGE_VALUE_ARB = 0x80AA;
	int GL_SAMPLE_COVERAGE_INVERT_ARB = 0x80AB;
	int GL_MULTISAMPLE_BIT_ARB = 0x20000000;

	void glSampleCoverageARB(@GLclampf float value, boolean invert);
}
