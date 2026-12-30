
package org.lwjgl.opengl;

public interface AMD_query_buffer_object {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetQueryObjectiv, GetQueryObjectuiv,
	 * GetQueryObjecti64v and GetQueryObjectui64v:
	 */
	int GL_QUERY_RESULT_NO_WAIT_AMD = 0x9194;

	/**
	 * Accepted by the &lt;target&gt; parameters of BindBuffer, BufferData,
	 * BufferSubData, MapBuffer, UnmapBuffer, MapBufferRange, GetBufferSubData,
	 * GetBufferParameteriv
	 * and GetBufferPointerv:
	 */
	int GL_QUERY_BUFFER_AMD = 0x9192;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_QUERY_BUFFER_BINDING_AMD = 0x9193;

}