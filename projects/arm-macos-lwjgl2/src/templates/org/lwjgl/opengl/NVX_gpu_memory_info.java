
package org.lwjgl.opengl;

/** Experimental extension, may be removed/changed in the future. */
public interface NVX_gpu_memory_info {

	/** Accepted by the &lt;pname&gt; parameter of GetIntegerv: */
	int GL_GPU_MEMORY_INFO_DEDICATED_VIDMEM_NVX = 0x9047;
	int GL_GPU_MEMORY_INFO_TOTAL_AVAILABLE_MEMORY_NVX = 0x9048;
	int GL_GPU_MEMORY_INFO_CURRENT_AVAILABLE_VIDMEM_NVX = 0x9049;
	int GL_GPU_MEMORY_INFO_EVICTION_COUNT_NVX = 0x904A;
	int GL_GPU_MEMORY_INFO_EVICTED_MEMORY_NVX = 0x904B;

}