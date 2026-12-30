
package org.lwjgl.opengles;

import org.lwjgl.opengl.GLSync;
import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.IntBuffer;
import java.nio.LongBuffer;

public interface APPLE_sync {

	/** Accepted as the &lt;pname&gt; parameter of GetInteger64vAPPLE: */
	int GL_MAX_SERVER_WAIT_TIMEOUT_APPLE = 0x9111;

	/** Accepted as the &lt;pname&gt; parameter of GetSyncivAPPLE: */
	int GL_OBJECT_TYPE_APPLE = 0x9112,
		SYNC_CONDITION_APPLE = 0x9113,
		SYNC_STATUS_APPLE    = 0x9114,
		SYNC_FLAGS_APPLE     = 0x9115;

	/** Returned in &lt;values&gt; for GetSynciv &lt;pname&gt; OBJECT_TYPE_APPLE: */
	int GL_SYNC_FENCE_APPLE = 0x9116;

	/** Returned in &lt;values&gt; for GetSyncivAPPLE &lt;pname&gt; SYNC_CONDITION_APPLE: */
	int GL_SYNC_GPU_COMMANDS_COMPLETE_APPLE = 0x9117;

	/** Returned in &lt;values&gt; for GetSyncivAPPLE &lt;pname&gt; SYNC_STATUS_APPLE: */
	int GL_UNSIGNALED_APPLE = 0x9118,
		SIGNALED_APPLE      = 0x9119;

	/** Accepted in the &lt;flags&gt; parameter of ClientWaitSyncAPPLE: */
	int GL_SYNC_FLUSH_COMMANDS_BIT_APPLE = 0x00000001;

	/** Accepted in the &lt;timeout&gt; parameter of WaitSyncAPPLE: */
	long GL_TIMEOUT_IGNORED_APPLE = 0xFFFFFFFFFFFFFFFFl;

	/** Returned by ClientWaitSyncAPPLE: */
	int GL_ALREADY_SIGNALED_APPLE = 0x911A,
		TIMEOUT_EXPIRED_APPLE     = 0x911B,
		CONDITION_SATISFIED_APPLE = 0x911C,
		WAIT_FAILED_APPLE         = 0x911D;

	/**
	 * Accepted by the &lt;type&gt; parameter of LabelObjectEXT and
	 * GetObjectLabelEXT:
	 */
	int GL_SYNC_OBJECT_APPLE = 0x8A53;

	@PointerWrapper("GLsync")
	org.lwjgl.opengl.GLSync glFenceSyncAPPLE(@GLenum int condition, @GLbitfield int flags);

	boolean glIsSyncAPPLE(@PointerWrapper("GLsync") org.lwjgl.opengl.GLSync sync);

	void glDeleteSyncAPPLE(@PointerWrapper("GLsync") org.lwjgl.opengl.GLSync sync);

	@GLenum
	int glClientWaitSyncAPPLE(@PointerWrapper("GLsync") org.lwjgl.opengl.GLSync sync, @GLbitfield int flags, @GLuint64 long timeout);

	void glWaitSyncAPPLE(@PointerWrapper("GLsync") org.lwjgl.opengl.GLSync sync, @GLbitfield int flags, @GLuint64 long timeout);

	@StripPostfix("params")
	void glGetInteger64vAPPLE(@GLenum int pname, @OutParameter @Check("1") @GLint64 LongBuffer params);

	@Alternate("glGetInteger64vAPPLE")
	@GLreturn("params")
	@StripPostfix(value = "params", hasPostfix = false)
	void glGetInteger64vAPPLE2(@GLenum int pname, @OutParameter @GLint64 LongBuffer params);

	@StripPostfix("values")
	void glGetSyncivAPPLE(@PointerWrapper("GLsync") org.lwjgl.opengl.GLSync sync, @GLenum int pname, @AutoSize("values") @GLsizei int bufSize,
	                      @OutParameter @GLsizei @Check(value = "1", canBeNull = true) IntBuffer length,
	                      @OutParameter IntBuffer values);

	@Alternate("glGetSyncivAPPLE")
	@GLreturn("values")
	@StripPostfix(value = "values", hasPostfix = false)
	void glGetSyncivAPPLE2(@PointerWrapper("GLsync") GLSync sync, @GLenum int pname, @Constant("1") @GLsizei int bufSize,
	                       @OutParameter @GLsizei @Constant("0L") IntBuffer length,
	                       @OutParameter IntBuffer values);

}