
package org.lwjgl.opengl;

public interface ARB_transform_feedback_overflow_query {

	/**
	 * Accepted by the &lt;target&gt; parameter of BeginQuery, EndQuery,
	 * BeginQueryIndexed, EndQueryIndexed, GetQueryiv, and GetQueryIndexediv:
	 */
	int GL_TRANSFORM_FEEDBACK_OVERFLOW_ARB        = 0x82EC,
		GL_TRANSFORM_FEEDBACK_STREAM_OVERFLOW_ARB = 0x82ED;

}