

package net.fabricmc.loom.test.integration.forge

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.test.util.CartesianProduct
import net.fabricmc.loom.test.util.GradleProjectTestTrait

import static net.fabricmc.loom.test.LoomTestConstants.STANDARD_TEST_VERSIONS
import static org.gradle.testkit.runner.TaskOutcome.SUCCESS

class SingleJarTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "build single jar mc (mc #mc, forge #forge, env #env, gradle #version)"() {
		setup:
		def gradle = gradleProject(project: 'forge/singleJar', version: version)
		gradle.buildGradle.text = gradle.buildGradle.text
				.replace('@MCVERSION@', mc)
				.replace('@FORGEVERSION@', forge)
				.replace('@ENV@', env)

		when:
		def result = gradle.run(task: 'build')

		then:
		result.task(':build').outcome == SUCCESS

		where:
		[mc, forge, env, version] << CartesianProduct.addValuesToEach(
		[
			['1.19.4', "45.0.43"],
			['1.18.1', "39.0.63"],
			['1.17.1', "37.0.67"]
		],
		['client', 'server'],
		STANDARD_TEST_VERSIONS
		)
	}
}
