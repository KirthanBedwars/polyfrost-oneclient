

package net.fabricmc.loom.test.integration.forge

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.DEFAULT_GRADLE
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class PatchedDecompileTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "decompile #mcVersion #forgeVersion"() {
		setup:
		def gradle = gradleProject(project: "forge/simple", version: DEFAULT_GRADLE)
		gradle.buildGradle.text = gradle.buildGradle.text.replace('@MCVERSION@', mcVersion)
				.replace('@FORGEVERSION@', forgeVersion)
				.replace('@MAPPINGS@', 'loom.officialMojangMappings()')
				.replace('@REPOSITORIES@', '')
				.replace('@PACKAGE@', 'net.minecraftforge:forge')
				.replace('@JAVA_VERSION@', javaVersion)

		when:
		def result = gradle.run(task: "genForgePatchedSources")

		then:
		result.task(":genForgePatchedSources").outcome == SUCCESS

		where:
		mcVersion | forgeVersion | javaVersion
		'1.19.2'  | "43.1.1"     | '17'
		'1.18.1'  | "39.0.63"    | '17'
		'1.17.1'  | "37.0.67"    | '16'
	}
}
