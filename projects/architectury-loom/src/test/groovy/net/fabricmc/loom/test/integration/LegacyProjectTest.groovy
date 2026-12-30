

package net.fabricmc.loom.test.integration

import java.nio.file.Path

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.PRE_RELEASE_GRADLE
import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class LegacyProjectTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "legacy build (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "legacy", version: version)

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS

		where:
		version << STANDARD_TEST_VERSIONS
	}

	@Unroll
	def "Unsupported minecraft (minecraft #version)"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: PRE_RELEASE_GRADLE)
		gradle.buildGradle << """
				loom {
                    noIntermediateMappings()
                }

                dependencies {
                    minecraft "com.mojang:minecraft:${version}"
                    mappings loom.layered() {
						// No names
					}

                    modImplementation "net.fabricmc:fabric-loader:0.12.12"
                }
			"""

		when:
		def result = gradle.run(task: "configureClientLaunch")

		then:
		result.task(":configureClientLaunch").outcome == SUCCESS

		where:
		version 		| _
		'1.13.2'		| _
		'1.12.2'		| _
		'1.8.9'			| _
		'1.7.10'		| _
		'1.7'			| _
		'1.6.4'			| _
		'1.4.7'			| _
		'1.3.2'			| _
	}

	@Unroll
	def "Ancient minecraft (minecraft #version)"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: PRE_RELEASE_GRADLE)
		gradle.buildGradle << """
				loom {
                    noIntermediateMappings()
					clientOnlyMinecraftJar()
                }

                dependencies {
                    minecraft "com.mojang:minecraft:${version}"
                    mappings loom.layered() {
						// No names
					}

                    modImplementation "net.fabricmc:fabric-loader:0.12.12"
                }
			"""

		when:
		def result = gradle.run(task: "configureClientLaunch")

		then:
		result.task(":configureClientLaunch").outcome == SUCCESS

		where:
		version 		| _
		'1.2.5'			| _
		'b1.8.1'		| _
		'a1.2.5'		| _
	}

	@Unroll
	def "Legacy merged"() {
		setup:
		def mappings = Path.of("src/test/resources/mappings/1.2.5-intermediary.tiny.zip").toAbsolutePath()
		def gradle = gradleProject(project: "minimalBase", version: PRE_RELEASE_GRADLE)

		gradle.buildGradle << """
                dependencies {
                    minecraft "com.mojang:minecraft:1.2.5"
                    mappings loom.layered() {
						// No names
					}

                    modImplementation "net.fabricmc:fabric-loader:0.15.7"
                }
			"""
		gradle.buildSrc("legacyMergedIntermediary")

		when:
		def result = gradle.run(task: "build", args: [
			"-Ploom.test.legacyMergedIntermediary.mappingPath=${mappings}"
		])

		then:
		result.task(":build").outcome == SUCCESS
	}
}
