
package org.lwjgl.opengl;

public interface ARB_fragment_program extends ARB_program {

	/**
	 * Accepted by the &lt;cap&gt; parameter of Disable, Enable, and IsEnabled, by the
	 * &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv, and GetDoublev,
	 * and by the &lt;target&gt; parameter of ProgramStringARB, BindProgramARB,
	 * ProgramEnvParameter4[df][v]ARB, ProgramLocalParameter4[df][v]ARB,
	 * GetProgramEnvParameter[df]vARB, GetProgramLocalParameter[df]vARB,
	 * GetProgramivARB and GetProgramStringARB.
	 */
	int GL_FRAGMENT_PROGRAM_ARB = 0x8804;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetProgramivARB:
	 */
	int GL_PROGRAM_ALU_INSTRUCTIONS_ARB = 0x8805;
	int GL_PROGRAM_TEX_INSTRUCTIONS_ARB = 0x8806;
	int GL_PROGRAM_TEX_INDIRECTIONS_ARB = 0x8807;
	int GL_PROGRAM_NATIVE_ALU_INSTRUCTIONS_ARB = 0x8808;
	int GL_PROGRAM_NATIVE_TEX_INSTRUCTIONS_ARB = 0x8809;
	int GL_PROGRAM_NATIVE_TEX_INDIRECTIONS_ARB = 0x880A;
	int GL_MAX_PROGRAM_ALU_INSTRUCTIONS_ARB = 0x880B;
	int GL_MAX_PROGRAM_TEX_INSTRUCTIONS_ARB = 0x880C;
	int GL_MAX_PROGRAM_TEX_INDIRECTIONS_ARB = 0x880D;
	int GL_MAX_PROGRAM_NATIVE_ALU_INSTRUCTIONS_ARB = 0x880E;
	int GL_MAX_PROGRAM_NATIVE_TEX_INSTRUCTIONS_ARB = 0x880F;
	int GL_MAX_PROGRAM_NATIVE_TEX_INDIRECTIONS_ARB = 0x8810;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_MAX_TEXTURE_COORDS_ARB = 0x8871;
	int GL_MAX_TEXTURE_IMAGE_UNITS_ARB = 0x8872;
}

