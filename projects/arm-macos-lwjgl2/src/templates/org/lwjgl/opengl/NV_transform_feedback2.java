
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

public interface NV_transform_feedback2 {

	/** Accepted by the &lt;target&gt; parameter of BindTransformFeedbackNV: */

	int GL_TRANSFORM_FEEDBACK_NV = 0x8E22;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetDoublev, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED_NV = 0x8E23;
	int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE_NV = 0x8E24;
	int GL_TRANSFORM_FEEDBACK_BINDING_NV = 0x8E25;

	void glBindTransformFeedbackNV(@GLenum int target, @GLuint int id);

	void glDeleteTransformFeedbacksNV(@AutoSize("ids") @GLsizei int n, @Const @GLuint IntBuffer ids);

	@Alternate("glDeleteTransformFeedbacksNV")
	void glDeleteTransformFeedbacksNV(@Constant("1") @GLsizei int n, @Constant(value = "APIUtil.getInt(caps, id)", keepParam = true) int id);

	void glGenTransformFeedbacksNV(@AutoSize("ids") @GLsizei int n, @OutParameter @GLuint IntBuffer ids);

	@Alternate("glGenTransformFeedbacksNV")
	@GLreturn("ids")
	void glGenTransformFeedbacksNV2(@Constant("1") @GLsizei int n, @OutParameter @GLuint IntBuffer ids);

	boolean glIsTransformFeedbackNV(@GLuint int id);

	void glPauseTransformFeedbackNV();

	void glResumeTransformFeedbackNV();

	void glDrawTransformFeedbackNV(@GLenum int mode, @GLuint int id);

}