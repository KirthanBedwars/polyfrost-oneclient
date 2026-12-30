

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.PRE_RELEASE_GRADLE
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class OfflineModeTest extends Specification implements GradleProjectTestTrait {
	// Test offline mode when running on a previously locked project
	@Unroll
	def "Offline refresh deps"() {
		setup:
		def gradle = gradleProject(project: "minimalBase", version: PRE_RELEASE_GRADLE)
		gradle.buildGradle << """
            dependencies {
                minecraft 'com.mojang:minecraft:1.20.4'
                mappings 'net.fabricmc:yarn:1.20.4+build.3:v2'
                modImplementation 'net.fabricmc:fabric-loader:0.15.6'
                modImplementation 'net.fabricmc.fabric-api:fabric-api:0.95.4+1.20.4'
            }

			import net.fabricmc.loom.util.Checksum
			def projectHash = Checksum.projectHash(getProject())
            println("%%" + projectHash + "%%")

            """.stripIndent()
		when:
		// Normal online run to populate the caches
		def result1 = gradle.run(task: "build")

		def projectHash = result1.output.split("%%")[1]

		// Create a dummy lock file to ensure that the loom cache is rebuilt on the next run
		def lockFile = new File(gradle.gradleHomeDir, "caches/polyfrost-loom/.${projectHash}.lock")
		lockFile.text = "12345"

		// Run with --offline to ensure that nothing is downloaded.
		def result2 = gradle.run(tasks: ["clean", "build"], args: ["--offline"])
		then:
		result1.task(":build").outcome == SUCCESS
		result2.task(":build").outcome == SUCCESS

		result2.output.contains("is currently held by pid '12345'")
		result2.output.contains("rebuilding loom cache")
	}
}
