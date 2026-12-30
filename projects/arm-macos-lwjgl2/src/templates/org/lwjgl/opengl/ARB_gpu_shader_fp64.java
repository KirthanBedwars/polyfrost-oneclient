
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.*;

@Dependent
@Extension(postfix = "")
public interface ARB_gpu_shader_fp64 {

	/**
	 * Returned in the &lt;type&gt; parameter of GetActiveUniform, and
	 * GetTransformFeedbackVarying:
	 */
	int GL_DOUBLE_VEC2 = 0x8FFC;
	int GL_DOUBLE_VEC3 = 0x8FFD;
	int GL_DOUBLE_VEC4 = 0x8FFE;
	int GL_DOUBLE_MAT2 = 0x8F46;
	int GL_DOUBLE_MAT3 = 0x8F47;
	int GL_DOUBLE_MAT4 = 0x8F48;
	int GL_DOUBLE_MAT2x3 = 0x8F49;
	int GL_DOUBLE_MAT2x4 = 0x8F4A;
	int GL_DOUBLE_MAT3x2 = 0x8F4B;
	int GL_DOUBLE_MAT3x4 = 0x8F4C;
	int GL_DOUBLE_MAT4x2 = 0x8F4D;
	int GL_DOUBLE_MAT4x3 = 0x8F4E;

	@Reuse("GL40")
	void glUniform1d(int location, double x);

	@Reuse("GL40")
	void glUniform2d(int location, double x, double y);

	@Reuse("GL40")
	void glUniform3d(int location, double x, double y, double z);

	@Reuse("GL40")
	void glUniform4d(int location, double x, double y, double z, double w);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniform1dv(int location, @AutoSize("value") @GLsizei int count, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniform2dv(int location, @AutoSize(value = "value", expression = " >> 1") @GLsizei int count, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniform3dv(int location, @AutoSize(value = "value", expression = " / 3") @GLsizei int count, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniform4dv(int location, @AutoSize(value = "value", expression = " >> 2") @GLsizei int count, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix2dv(int location, @AutoSize(value = "value", expression = " >> 2") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix3dv(int location, @AutoSize(value = "value", expression = " / (3 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix4dv(int location, @AutoSize(value = "value", expression = " >> 4") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix2x3dv(int location, @AutoSize(value = "value", expression = " / (2 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix2x4dv(int location, @AutoSize(value = "value", expression = " >> 3") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix3x2dv(int location, @AutoSize(value = "value", expression = " / (3 * 2)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix3x4dv(int location, @AutoSize(value = "value", expression = " / (3 * 4)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix4x2dv(int location, @AutoSize(value = "value", expression = " >> 3") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("value")
	void glUniformMatrix4x3dv(int location, @AutoSize(value = "value", expression = " / (4 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Reuse("GL40")
	@StripPostfix("params")
	void glGetUniformdv(@GLuint int program, int location, @OutParameter @Check DoubleBuffer params);

	// ----

	@Dependent("GL_EXT_direct_state_access")
	void glProgramUniform1dEXT(@GLuint int program, int location, double x);

	@Dependent("GL_EXT_direct_state_access")
	void glProgramUniform2dEXT(@GLuint int program, int location, double x, double y);

	@Dependent("GL_EXT_direct_state_access")
	void glProgramUniform3dEXT(@GLuint int program, int location, double x, double y, double z);

	@Dependent("GL_EXT_direct_state_access")
	void glProgramUniform4dEXT(@GLuint int program, int location, double x, double y, double z, double w);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value="value", extension="EXT")
	void glProgramUniform1dvEXT(@GLuint int program, int location, @AutoSize(value = "value") @GLsizei int count, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniform2dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 1") @GLsizei int count, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniform3dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / 3") @GLsizei int count, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniform4dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 2") @GLsizei int count, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix2dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 2") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix3dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / (3 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix4dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 4") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix2x3dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / (2 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix2x4dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 3") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix3x2dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / (3 * 2)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix3x4dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / (3 * 4)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix4x2dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " >> 3") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "value", extension = "EXT")
	void glProgramUniformMatrix4x3dvEXT(@GLuint int program, int location, @AutoSize(value = "value", expression = " / (4 * 3)") @GLsizei int count, boolean transpose, @Const DoubleBuffer value);

}