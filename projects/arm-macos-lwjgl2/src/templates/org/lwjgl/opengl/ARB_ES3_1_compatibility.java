
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Reuse;
import org.lwjgl.util.generator.opengl.GLbitfield;

public interface ARB_ES3_1_compatibility {

	@Reuse("GL45")
	void glMemoryBarrierByRegion(@GLbitfield int barriers);

}