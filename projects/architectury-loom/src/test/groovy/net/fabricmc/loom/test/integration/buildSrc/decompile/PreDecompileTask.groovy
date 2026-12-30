

package net.fabricmc.loom.test.integration.buildSrc.decompile

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

abstract class PreDecompileTask extends DefaultTask {
	@OutputFile
	abstract RegularFileProperty getOutputFile()

	@TaskAction
	def run() {
		println("Writing test file")
		getOutputFile().asFile.get().text = "Test"
	}
}
