

package net.fabricmc.loom.test.integration

import java.util.jar.JarFile

import com.google.gson.JsonParser
import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class MixinApAutoRefmapTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "mixinApAutoRefmap", version: version)

		if (!version.startsWith("7")) {
			// Update the shadow plugin on Gradle 8
			// TODO Gradle 8, move to the test build.gradle.
			gradle.buildGradle.text = gradle.buildGradle.text.replace("'7.0.0'", "'8.1.1'")
		}

		when:
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS

		// verify the ref-map name is correctly generated
		def jar = new JarFile(gradle.getOutputFile("fabric-example-mod-1.0.0-universal.jar").absoluteFile)
		jar.getEntry("refmap0000.json") == null
		jar.getEntry("refmap0001.json") != null
		jar.getEntry("refmap0002.json") != null
		jar.getEntry("refmap0003.json") != null

		def j1 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("main.mixins.json"))))
		j1.asJsonObject.getAsJsonPrimitive("refmap").getAsString() == "refmap0001.json"

		def j2 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("blabla.json"))))
		j2.asJsonObject.getAsJsonPrimitive("refmap").getAsString() == "refmap0002.json"

		def j3 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("m1_1.mixins.json"))))
		j3.asJsonObject.getAsJsonPrimitive("refmap").getAsString() == "refmap0003.json"

		def j4 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("m1_2.mixins.json"))))
		!j4.asJsonObject.has("refmap")

		def j5 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("irrelevant.mixins.json"))))
		!j5.asJsonObject.has("refmap")

		def j6 = JsonParser.parseReader(new InputStreamReader(jar.getInputStream(jar.getEntry("subfolder/subfolder.mixins.json"))))
		j6.asJsonObject.getAsJsonPrimitive("refmap").getAsString() == "refmap0001.json"

		where:
		version << STANDARD_TEST_VERSIONS
	}
}
