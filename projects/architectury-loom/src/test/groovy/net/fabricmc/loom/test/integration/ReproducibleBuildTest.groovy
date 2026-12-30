

package net.fabricmc.loom.test.integration

import com.google.common.hash.HashCode
import com.google.common.hash.Hashing
import com.google.common.io.Files
import spock.lang.Specification
import spock.lang.Unroll
import spock.util.environment.RestoreSystemProperties

import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static java.lang.System.setProperty
import static net.fabricmc.loom.test.LoomTestConstants.*
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class ReproducibleBuildTest extends Specification implements GradleProjectTestTrait {
	@RestoreSystemProperties
	@Unroll
	def "build (gradle #version)"() {
		setup:
		def gradle = gradleProject(project: "reproducible", version: version)

		when:
		setProperty('loom.test.reproducible', 'true')
		def result = gradle.run(task: "build")

		then:
		result.task(":build").outcome == SUCCESS
		generateMD5(gradle.getOutputFile("fabric-example-mod-1.0.0.jar")) == modHash
		generateMD5(gradle.getOutputFile("fabric-example-mod-1.0.0-sources.jar")) == sourceHash

		where:
		version              | modHash                               | sourceHash
		DEFAULT_GRADLE       | "207bd75aa34fc996a97e962dd98b61d5"    | "8e8fac2a5e32fc872e6cf0f9ccc55cfd"
		PRE_RELEASE_GRADLE   | "207bd75aa34fc996a97e962dd98b61d5"    | "8e8fac2a5e32fc872e6cf0f9ccc55cfd"
	}

	String generateMD5(File file) {
		HashCode hash = Files.asByteSource(file).hash(Hashing.md5())
		return hash.asBytes().encodeHex() as String
	}
}
