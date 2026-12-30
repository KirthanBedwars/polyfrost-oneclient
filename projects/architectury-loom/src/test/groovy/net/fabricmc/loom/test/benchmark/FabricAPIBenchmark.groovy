

package net.fabricmc.loom.test.benchmark

import groovy.time.TimeCategory
import groovy.time.TimeDuration

import net.fabricmc.loom.test.LoomTestConstants
import net.fabricmc.loom.test.util.GradleProjectTestTrait

/**
 * Run this class, passing a working dir as the first argument.
 * Allow for one warm up run before profiling, follow up runs should not be using the network.
 */
@Singleton
class FabricAPIBenchmark implements GradleProjectTestTrait {
	def run(File dir) {
		def gradle = gradleProject(
				version: LoomTestConstants.DEFAULT_GRADLE,
				projectDir: new File(dir, "project"),
				gradleHomeDir: new File(dir, "gradlehome"),
				allowExistingRepo: true,

				repo: "https://github.com/FabricMC/fabric.git",
				commit: "efa5891941a32589207dc58c2e77183d599465b8",
				patch: "fabric_api"
				)

		gradle.enableMultiProjectOptimisation()

		if (!gradle.buildGradle.text.contains("loom.mixin.useLegacyMixinAp")) {
			gradle.buildGradle << """
				allprojects {
					loom.mixin.useLegacyMixinAp = false
				}
				""".stripIndent()
		}

		def timeStart = new Date()

		def result = gradle.run(tasks: [
			"clean",
			"build",
			"-x",
			"test",
			"-x",
			"check",
			"-x",
			":fabric-data-generation-api-v1:runDatagen"
		], args: [])

		def timeStop = new Date()
		TimeDuration duration = TimeCategory.minus(timeStop, timeStart)
		println(duration)
	}

	static void main(String[] args) {
		getInstance().run(new File(args[0]))
		System.exit(0)
	}
}
