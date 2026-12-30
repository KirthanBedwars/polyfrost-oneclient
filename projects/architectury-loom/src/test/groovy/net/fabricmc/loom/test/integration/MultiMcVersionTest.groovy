

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class MultiMcVersionTest extends Specification implements GradleProjectTestTrait {
	static List<String> versions = [
		'fabric-1.14.4',
		'fabric-1.15',
		'fabric-1.15.2',
		'fabric-1.16',
		'fabric-1.16.5',
		'fabric-1.17',
		'fabric-1.17.1',
		'fabric-1.18',
		'fabric-1.18.2',
		'fabric-1.19',
		'fabric-1.19.3'
	]

	@Unroll
	def "build (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "multi-mc-versions", version: version)

		versions.forEach {
			// Make dir as its now required by Gradle
			new File(gradle.projectDir, it).mkdir()
		}

		when:
		def result = gradle.run(tasks: "build")

		then:
		result.task(":build").outcome == SUCCESS
		versions.forEach {
			result.task(":$it:build").outcome == SUCCESS
		}

		where:
		version << STANDARD_TEST_VERSIONS
	}
}
