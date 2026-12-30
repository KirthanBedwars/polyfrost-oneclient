
package org.lwjgl.opengles;

public interface QCOM_binning_control {

	/** Accepted by the &lt;target&gt; parameter of Hint: */
	int GL_BINNING_CONTROL_HINT_QCOM = 0x8FB0;

	/** Accepted by the &lt;hint&gt; parameter of Hint: */
	int GL_CPU_OPTIMIZED_QCOM                = 0x8FB1,
		GL_GPU_OPTIMIZED_QCOM                = 0x8FB2,
		GL_RENDER_DIRECT_TO_FRAMEBUFFER_QCOM = 0x8FB3,
		GL_DONT_CARE                         = 0x1100;

}