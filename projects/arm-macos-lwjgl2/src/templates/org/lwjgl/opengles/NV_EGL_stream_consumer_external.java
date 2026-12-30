
package org.lwjgl.opengles;

public interface NV_EGL_stream_consumer_external {

	/** Accepted as a target in the &lt;target&gt; parameter of BindTexture: */
	int GL_TEXTURE_EXTERNAL_OES = 0x8D65;

	/** Returned in the &lt;type&gt; parameter of GetActiveUniform: */
	int GL_SAMPLER_EXTERNAL_OES = 0x8D66;

	/** Accepted as &lt;value&gt; in GetIntegerv() and GetFloatv() queries: */
	int GL_TEXTURE_BINDING_EXTERNAL_OES = 0x8D67;

	/** Accepted as &lt;value&gt; in GetTexParameter*() queries: */
	int GL_REQUIRED_TEXTURE_IMAGE_UNITS_OES = 0x8D68;

}