
package org.lwjgl.opengl;

import org.lwjgl.opencl.CLContext;
import org.lwjgl.opencl.CLEvent;
import org.lwjgl.util.generator.Extension;
import org.lwjgl.util.generator.Imports;
import org.lwjgl.util.generator.PointerWrapper;
import org.lwjgl.util.generator.opengl.GLbitfield;

@Imports("org.lwjgl.opencl.*")
@Extension(postfix = "ARB", className = "ARBCLEvent")
public interface ARB_cl_event {

	/** Returned in &lt;values&gt; for GetSynciv &lt;pname&gt; OBJECT_TYPE. */
	int GL_SYNC_CL_EVENT_ARB = 0x8240;

	/** Returned in &lt;values&gt; for GetSynciv &lt;pname&gt; SYNC_CONDITION. */
	int GL_SYNC_CL_EVENT_COMPLETE_ARB = 0x8241;

	@PointerWrapper("GLsync")
	GLSync glCreateSyncFromCLeventARB(@PointerWrapper("cl_context") CLContext context, @PointerWrapper("cl_event") CLEvent event, @GLbitfield int flags);

}