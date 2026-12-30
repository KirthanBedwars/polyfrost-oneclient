

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.*
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class DependencyResolutionManagementTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "dependencyResolutionManagement", version: version)

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":basic:build").outcome == SUCCESS
		result.task(":projmap:build").outcome == SUCCESS

		where:
		version << STANDARD_TEST_VERSIONS
	}
}
