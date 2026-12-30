
/*
 * Created by LWJGL.
 * Date: 2004-03-30
 * Time: 9:55:38 pm
 */

package org.lwjgl.test.opengl.shaders;

import static org.lwjgl.opengl.ARBFragmentShader.*;
import static org.lwjgl.opengl.ARBShaderObjects.*;
import static org.lwjgl.opengl.ARBVertexShader.*;
import static org.lwjgl.opengl.GL11.*;

final class ShaderFSH extends Shader {

	final String vshFile;
	final String vshSource;

	final int vshID;

	final String fshFile;
	final String fshSource;

	final int fshID;

	final int programID;

	final int uniformLocation;

	ShaderFSH(final String vshFile, final String fshFile) {
		// Initialize the vertex shader.
		this.vshFile = vshFile;
		vshSource = getShaderText(vshFile);

		vshID = glCreateShaderObjectARB(GL_VERTEX_SHADER_ARB);
		glShaderSourceARB(vshID, vshSource);
		glCompileShaderARB(vshID);

		printShaderObjectInfoLog(this.vshFile, vshID);

		if ( glGetObjectParameteriARB(vshID, GL_OBJECT_COMPILE_STATUS_ARB) == GL_FALSE )
			ShadersTest.kill("A compilation error occured in a vertex shader.");

		// Initialize the fragment shader.
		this.fshFile = fshFile;
		fshSource = getShaderText(fshFile);

		fshID = glCreateShaderObjectARB(GL_FRAGMENT_SHADER_ARB);
		glShaderSourceARB(fshID, fshSource);
		glCompileShaderARB(fshID);

		printShaderObjectInfoLog(this.fshFile, fshID);

		if ( glGetObjectParameteriARB(fshID, GL_OBJECT_COMPILE_STATUS_ARB) == GL_FALSE )
			ShadersTest.kill("A compilation error occured in a fragment shader.");

		// Initialize the shader program.
		programID = glCreateProgramObjectARB();

		glAttachObjectARB(programID, vshID);
		glAttachObjectARB(programID, fshID);

		glLinkProgramARB(programID);

		printShaderProgramInfoLog(programID);

		if ( glGetObjectParameteriARB(programID, GL_OBJECT_LINK_STATUS_ARB) == GL_FALSE )
			ShadersTest.kill("A linking error occured in a shader program.");

		uniformLocation = getUniformLocation(programID, "UNIFORMS");
	}

	void render() {
		glUseProgramObjectARB(programID);

		glUniform4fARB(uniformLocation,
		               ShadersTest.getSin(), ShadersTest.getSpecularity() * 8.0f,
		               -ShadersTest.getDisplayWidth() * 0.5f, -ShadersTest.getDisplayHeight() * 0.5f);

		ShadersTest.renderObject();

		glUseProgramObjectARB(0);
	}

	void cleanup() {
		glDetachObjectARB(programID, vshID);
		glDetachObjectARB(programID, fshID);

		glDeleteObjectARB(vshID);
		glDeleteObjectARB(fshID);

		glDeleteObjectARB(programID);
	}

}