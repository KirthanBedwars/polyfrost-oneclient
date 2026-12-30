

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class DataGenerationTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "dataGeneration (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: version)
		gradle.buildGradle << '''
                fabricApi {
                    configureDataGeneration()
                }

                dependencies {
                    minecraft "com.mojang:minecraft:1.20.2"
                    mappings "net.fabricmc:yarn:1.20.2+build.4:v2"
                    modImplementation "net.fabricmc:fabric-loader:0.14.23"
                    modImplementation "net.fabricmc.fabric-api:fabric-api:0.90.0+1.20.2"
                }
            '''
		when:
		def result = gradle.run(task: "runDatagen")

		then:
		result.task(":runDatagen").outcome == SUCCESS

		where:
		version << STANDARD_TEST_VERSIONS
	}

	@Unroll
	def "dataGeneration sourceset (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: version)
		gradle.buildGradle << '''
                // Must configure the main mod
                loom.mods {
                    "example" {
                        sourceSet sourceSets.main
                    }
                }

                fabricApi {
                    configureDataGeneration {
                        createSourceSet = true
                        createRunConfiguration = true
                        modId = "example-datagen"
                        strictValidation = true
                    }
                }

                dependencies {
                    minecraft "com.mojang:minecraft:1.20.2"
                    mappings "net.fabricmc:yarn:1.20.2+build.4:v2"
                    modImplementation "net.fabricmc:fabric-loader:0.14.23"
                    modImplementation "net.fabricmc.fabric-api:fabric-api:0.90.0+1.20.2"

                    modDatagenImplementation fabricApi.module("fabric-data-generation-api-v1", "0.90.0+1.20.2")
                }

                println("%%" + loom.runs.datagen.configName + "%%")
            '''
		when:
		def result = gradle.run(task: "runDatagen")

		then:
		result.task(":runDatagen").outcome == SUCCESS
		result.output.contains("%%Data Generation%%")

		where:
		version << STANDARD_TEST_VERSIONS
	}
}
