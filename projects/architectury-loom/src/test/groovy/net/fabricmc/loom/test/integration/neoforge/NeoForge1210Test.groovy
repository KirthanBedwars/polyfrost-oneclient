

package net.fabricmc.loom.test.integration.neoforge

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.DEFAULT_GRADLE
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class NeoForge1210Test extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build #mcVersion #neoforgeVersion #mappings #patches"() {
		if (Integer.valueOf(System.getProperty("java.version").split("\\.")[0]) < 21) {
			println("This test requires Java 21. Currently you have Java ${System.getProperty("java.version")}.")
			return
		}

		setup:
		def gradle = gradleProject(project: "neoforge/1210", version: DEFAULT_GRADLE)
		gradle.buildGradle.text = gradle.buildGradle.text.replace('@MCVERSION@', mcVersion)
				.replace('@NEOFORGEVERSION@', neoforgeVersion)
				.replace('MAPPINGS', mappings) // Spotless doesn't like the @'s
				.replace('PATCHES', patches)

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS

		where:
		mcVersion | neoforgeVersion | mappings | patches
		'1.21'  | '21.0.77-beta' | 'loom.officialMojangMappings()' | ''
		'1.21'  | '21.0.77-beta' | "'net.fabricmc:yarn:1.21+build.1:v2'" | "'dev.architectury:yarn-mappings-patch-neoforge:1.21+build.4'"
	}
}
