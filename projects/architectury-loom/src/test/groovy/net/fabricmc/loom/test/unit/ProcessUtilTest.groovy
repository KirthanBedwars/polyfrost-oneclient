

package net.fabricmc.loom.test.unit

import org.gradle.api.logging.LogLevel
import spock.lang.Specification

import net.fabricmc.loom.util.ProcessUtil

class ProcessUtilTest extends Specification {
	def "print process info"() {
		when:
		def output = new ProcessUtil(LogLevel.DEBUG).printWithParents(ProcessHandle.current())

		then:
		// Just a simple check to see if the output is not empty
		!output.isEmpty()
	}
}
