

package net.fabricmc.loom.test.integration.architectury

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class CraneTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build with crane (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: 'minimalBase', version: version)
		gradle.buildGradle << """
			dependencies {
				minecraft 'com.mojang:minecraft:1.17.1'
				mappings loom.layered {
					officialMojangMappings()
					crane 'dev.architectury:crane:1.17.1+build.15'
				}
				modImplementation 'net.fabricmc:fabric-loader:0.14.19'
			}
		"""

		when:
		def result = gradle.run(task: 'build')

		then:
		result.task(':build').outcome == SUCCESS

		where:
		version << STANDARD_TEST_VERSIONS
	}
}
