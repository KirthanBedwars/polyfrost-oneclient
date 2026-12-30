

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.*
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class DecompileTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "#decompiler gradle #version"() {
		setup:
		def gradle = gradleProject(project: "decompile", version: version)

		when:
		def result = gradle.run(task: task)

		then:
		result.task(":${task}").outcome == SUCCESS

		where:
		decompiler 		| task								| version
		'fernflower'	| "genSourcesWithFernFlower"		| PRE_RELEASE_GRADLE
		'cfr' 			| "genSourcesWithCfr"				| PRE_RELEASE_GRADLE
		'vineflower' 	| "genSourcesWithVineflower"		| PRE_RELEASE_GRADLE
	}

	@Unroll
	def "custom decompiler (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: version)
		gradle.buildSrc("decompile")
		gradle.buildGradle << '''
                dependencies {
                    minecraft "com.mojang:minecraft:1.18.1"
                    mappings "net.fabricmc:yarn:1.18.1+build.18:v2"
                }
            '''
		when:
		def result = gradle.run(task: "genSourcesWithCustom")

		then:
		result.task(":genSourcesWithCustom").outcome == SUCCESS
		result.task(":preDecompile").outcome == SUCCESS
		result.output.contains("Writing test file")
		result.output.contains("Running custom decompiler")

		where:
		version << STANDARD_TEST_VERSIONS
	}

	def "decompile cache"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: PRE_RELEASE_GRADLE, gradleHomeDir: File.createTempDir())
		gradle.buildSrc("decompile")
		gradle.buildGradle << '''
                dependencies {
                    minecraft "com.mojang:minecraft:1.20.4"
                    mappings "net.fabricmc:yarn:1.20.4+build.3:v2"
                }
		'''

		when:
		def result = gradle.run(tasks: ["genSourcesWithVineflower"], args: ["--use-cache", "--info"])

		// Add fabric API to the project, this introduces some transitive access wideners
		gradle.buildGradle << '''
                dependencies {
                    modImplementation "net.fabricmc.fabric-api:fabric-api:0.96.4+1.20.4"
                }
		'''

		def result2 = gradle.run(tasks: ["genSourcesWithVineflower"], args: ["--use-cache", "--info"])

		// And run again, with no changes
		def result3 = gradle.run(tasks: ["genSourcesWithVineflower"], args: ["--use-cache", "--info"])

		then:
		result.task(":genSourcesWithVineflower").outcome == SUCCESS
		result2.task(":genSourcesWithVineflower").outcome == SUCCESS
		result3.task(":genSourcesWithVineflower").outcome == SUCCESS
	}
}
