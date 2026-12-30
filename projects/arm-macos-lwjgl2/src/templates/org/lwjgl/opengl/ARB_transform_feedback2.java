
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

public interface ARB_transform_feedback2 {

	/** Accepted by the &lt;target&gt; parameter of BindTransformFeedback: */
	int GL_TRANSFORM_FEEDBACK = 0x8E22;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetDoublev, GetIntegerv,
	 * and GetFloatv:
	 */
	int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED = 0x8E23;
	int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE = 0x8E24;
	int GL_TRANSFORM_FEEDBACK_BINDING = 0x8E25;

	@Reuse("GL40")
	void glBindTransformFeedback(@GLenum int target, @GLuint int id);

	@Reuse("GL40")
	void glDeleteTransformFeedbacks(@AutoSize("ids") @GLsizei int n, @Const @GLuint IntBuffer ids);

	@Reuse("GL40")
	@Alternate("glDeleteTransformFeedbacks")
	void glDeleteTransformFeedbacks(@Constant("1") @GLsizei int n, @Constant(value = "APIUtil.getInt(caps, id)", keepParam = true) int id);

	@Reuse("GL40")
	void glGenTransformFeedbacks(@AutoSize("ids") @GLsizei int n, @OutParameter @GLuint IntBuffer ids);

	@Reuse("GL40")
	@Alternate("glGenTransformFeedbacks")
	@GLreturn("ids")
	void glGenTransformFeedbacks2(@Constant("1") @GLsizei int n, @OutParameter @GLuint IntBuffer ids);

	@Reuse("GL40")
	boolean glIsTransformFeedback(@GLuint int id);

	@Reuse("GL40")
	void glPauseTransformFeedback();

	@Reuse("GL40")
	void glResumeTransformFeedback();

	@Reuse("GL40")
	void glDrawTransformFeedback(@GLenum int mode, @GLuint int id);

}