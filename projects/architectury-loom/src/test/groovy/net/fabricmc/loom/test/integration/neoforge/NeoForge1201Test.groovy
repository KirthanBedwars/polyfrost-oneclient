

package net.fabricmc.loom.test.integration.neoforge

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.DEFAULT_GRADLE
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class NeoForge1201Test extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build #mcVersion #forgeVersion #mappings"() {
		setup:
		def gradle = gradleProject(project: "forge/simple", version: DEFAULT_GRADLE)
		gradle.buildGradle.text = gradle.buildGradle.text.replace('@MCVERSION@', mcVersion)
				.replace('@FORGEVERSION@', forgeVersion)
				.replace('@MAPPINGS@', mappings)
				.replace('@REPOSITORIES@', 'maven { url "https://maven.neoforged.net/releases/" }')
				.replace('@PACKAGE@', 'net.neoforged:forge')
				.replace('@JAVA_VERSION@', '17')

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS

		where:
		mcVersion | forgeVersion | mappings
		'1.20.1'  | "47.1.79"    | "loom.officialMojangMappings()"
		'1.20.1'  | "47.1.79"    | "'net.fabricmc:yarn:1.20.1+build.1:v2'"
	}
}
