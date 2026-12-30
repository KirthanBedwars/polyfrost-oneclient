
package org.lwjgl.opengl;

public interface KHR_context_flush_control {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetIntegerv, GetFloatv, GetBooleanv
	 * GetDoublev and GetInteger64v:
	 */
	int GL_CONTEXT_RELEASE_BEHAVIOR = 0x82FB;

	/**
	 * Returned in &lt;data&gt; by GetIntegerv, GetFloatv, GetBooleanv
	 * GetDoublev and GetInteger64v when &lt;pname&gt; is
	 * GL_CONTEXT_RELEASE_BEHAVIOR:
	 */
	int GL_CONTEXT_RELEASE_BEHAVIOR_FLUSH = 0x82FC;

}