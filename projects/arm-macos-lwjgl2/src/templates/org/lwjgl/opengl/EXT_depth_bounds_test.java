
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLclampd;

public interface EXT_depth_bounds_test {

	/**
	 Accepted by the &lt;cap&gt; parameter of Enable, Disable, and IsEnabled,
	 and by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 GetFloatv, and GetDoublev:
	 */
	int GL_DEPTH_BOUNDS_TEST_EXT = 0x8890;

	/**
	 Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 GetFloatv, and GetDoublev:
	 */
	int GL_DEPTH_BOUNDS_EXT = 0x8891;

	void glDepthBoundsEXT(@GLclampd double zmin, @GLclampd double zmax);
}
