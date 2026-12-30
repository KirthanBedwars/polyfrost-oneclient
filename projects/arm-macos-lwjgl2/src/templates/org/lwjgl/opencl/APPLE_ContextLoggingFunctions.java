
package org.lwjgl.opencl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opencl.*;

import java.nio.ByteBuffer;

@Private
@CLPlatformExtension
@CLDeviceExtension
@Extension(postfix = "APPLE", nativeName = "cl_APPLE_ContextLoggingFunctions")
public interface APPLE_ContextLoggingFunctions {

	@Extern
	void clLogMessagesToSystemLogAPPLE(@Check @Const @cl_char ByteBuffer errstr,
	                                   @Const @cl_void ByteBuffer private_info,
	                                   @AutoSize("private_info") @size_t long cb,
	                                   @Check @cl_void ByteBuffer user_data);

	@Extern
	void clLogMessagesToStdoutAPPLE(@Check @Const @cl_char ByteBuffer errstr,
	                                @Const @cl_void ByteBuffer private_info,
	                                @AutoSize("private_info") @size_t long cb,
	                                @Check @cl_void ByteBuffer user_data);

	@Extern
	void clLogMessagesToStderrAPPLE(@Check @Const @cl_char ByteBuffer errstr,
	                                @Const @cl_void ByteBuffer private_info,
	                                @AutoSize("private_info") @size_t long cb,
	                                @Check @cl_void ByteBuffer user_data);

}