
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.EGLuint64NV;

public interface NV_system_time {

	@EGLuint64NV
	long glGetSystemTimeFrequencyNV();

	@EGLuint64NV
	long glGetSystemTimeNV();

}