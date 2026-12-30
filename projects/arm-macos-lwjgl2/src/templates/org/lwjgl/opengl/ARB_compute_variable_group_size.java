
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLuint;

public interface ARB_compute_variable_group_size {

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetIntegerv, GetBooleanv, GetFloatv,
	 * GetDoublev and GetInteger64v:
	 */
	int GL_MAX_COMPUTE_VARIABLE_GROUP_INVOCATIONS_ARB = 0x9344,
		GL_MAX_COMPUTE_FIXED_GROUP_INVOCATIONS_ARB    = 0x90EB;
	/**
	 * Accepted by the &lt;pname&gt; parameter of GetIntegeri_v, GetBooleani_v,
	 * GetFloati_v, GetDoublei_v and GetInteger64i_v:
	 */
	int GL_MAX_COMPUTE_VARIABLE_GROUP_SIZE_ARB = 0x9345,
		GL_MAX_COMPUTE_FIXED_GROUP_SIZE_ARB    = 0x91BF;

	void glDispatchComputeGroupSizeARB(@GLuint int num_groups_x, @GLuint int num_groups_y,
	                                   @GLuint int num_groups_z, @GLuint int group_size_x,
	                                   @GLuint int group_size_y, @GLuint int group_size_z);

}