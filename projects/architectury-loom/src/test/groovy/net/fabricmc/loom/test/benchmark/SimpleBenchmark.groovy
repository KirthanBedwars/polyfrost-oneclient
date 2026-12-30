

package net.fabricmc.loom.test.benchmark

import groovy.time.TimeCategory
import groovy.time.TimeDuration

import net.fabricmc.loom.test.LoomTestConstants
import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

/**
 * Run this class, passing a working dir as the first argument.
 * Allow for one warm up run before profiling, follow up runs should not be using the network.
 */
@Singleton
class SimpleBenchmark implements GradleProjectTestTrait {
	def run(File dir) {
		def gradle = gradleProject(
				project: "minimalBase",
				version: LoomTestConstants.PRE_RELEASE_GRADLE,
				projectDir: new File(dir, "project"),
				gradleHomeDir: new File(dir, "gradlehome")
				)

		gradle.buildGradle << '''
                dependencies {
                    minecraft "com.mojang:minecraft:1.18.1"
                    mappings "net.fabricmc:yarn:1.18.1+build.17:v2"
                    modImplementation "net.fabricmc.fabric-api:fabric-api:0.45.1+1.18"
                }
            '''

		def timeStart = new Date()

		def result = gradle.run(tasks: ["clean", "build"])

		def timeStop = new Date()
		TimeDuration duration = TimeCategory.minus(timeStop, timeStart)
		println(duration)

		assert result.task(":build").outcome == SUCCESS

		System.exit(0)
	}

	static void main(String[] args) {
		getInstance().run(new File(args[0]))
	}
}
