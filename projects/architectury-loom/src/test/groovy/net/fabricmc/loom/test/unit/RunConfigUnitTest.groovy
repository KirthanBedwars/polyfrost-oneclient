

package net.fabricmc.loom.test.unit

import spock.lang.Specification

import net.fabricmc.loom.configuration.ide.RunConfig

class RunConfigUnitTest extends Specification {
	def "escape arguments"() {
		when:
		def args = RunConfig.joinArguments([
			"-Dfabric.test=123",
			"-Dfabric.test=abc 123"
		])

		then:
		args == '-Dfabric.test=123 "-Dfabric.test=abc 123"'
	}
}
