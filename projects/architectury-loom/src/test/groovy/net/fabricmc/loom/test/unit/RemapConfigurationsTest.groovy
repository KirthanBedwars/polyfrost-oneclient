

package net.fabricmc.loom.test.unit

import org.gradle.api.tasks.SourceSet
import spock.lang.Specification

import net.fabricmc.loom.api.RemapConfigurationSettings
import net.fabricmc.loom.configuration.RemapConfigurations
import net.fabricmc.loom.test.util.GradleTestUtil

class RemapConfigurationsTest extends Specification {
	private static final RemapConfigurations.ConfigurationOption IMPLEMENTATION_OPTION = new RemapConfigurations.ConfigurationOption(SourceSet.&getImplementationConfigurationName, true, true, RemapConfigurationSettings.PublishingMode.RUNTIME_ONLY)

	def "testmod impl name"() {
		given:
		def sourceSet = GradleTestUtil.mockSourceSet("testmod")
		when:
		def name = IMPLEMENTATION_OPTION.name(sourceSet)
		then:
		name == "modTestmodImplementation"
	}

	def "main impl name"() {
		given:
		def sourceSet = GradleTestUtil.mockSourceSet("main")
		when:
		def name = IMPLEMENTATION_OPTION.name(sourceSet)
		then:
		name == "modImplementation"
	}
}
