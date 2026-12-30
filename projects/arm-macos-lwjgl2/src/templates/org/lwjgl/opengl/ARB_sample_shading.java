
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLclampf;

public interface ARB_sample_shading {

	/**
	 * Accepted by the &lt;cap&gt; parameter of Enable, Disable, and IsEnabled,
	 * and by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_SAMPLE_SHADING_ARB = 0x8C36;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetDoublev,
	 * GetIntegerv, and GetFloatv:
	 */
	int GL_MIN_SAMPLE_SHADING_VALUE_ARB = 0x8C37;

	void glMinSampleShadingARB(@GLclampf float value);

}