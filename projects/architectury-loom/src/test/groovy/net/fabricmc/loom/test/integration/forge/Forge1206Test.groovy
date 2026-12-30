

package net.fabricmc.loom.test.integration.forge

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.DEFAULT_GRADLE
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class Forge1206Test extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build #mcVersion #neoforgeVersion #mappings #patches"() {
		if (Integer.valueOf(System.getProperty("java.version").split("\\.")[0]) < 21) {
			println("This test requires Java 21. Currently you have Java ${System.getProperty("java.version")}.")
			return
		}

		setup:
		def gradle = gradleProject(project: "forge/1206", version: DEFAULT_GRADLE)
		gradle.buildGradle.text = gradle.buildGradle.text.replace('@MCVERSION@', mcVersion)
				.replace('@FORGEVERSION@', neoforgeVersion)
				.replace('MAPPINGS', mappings) // Spotless doesn't like the @'s
				.replace('PATCHES', patches)

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS

		where:
		mcVersion | neoforgeVersion | mappings | patches
		'1.20.6'  | '1.20.6-50.1.3' | 'loom.officialMojangMappings()' | ''
	}
}
