

package net.fabricmc.loom.test.unit.processor

import spock.lang.Specification

import net.fabricmc.loom.api.processor.SpecContext
import net.fabricmc.loom.configuration.processors.MinecraftJarProcessorManager
import net.fabricmc.loom.test.util.processor.TestMinecraftJarProcessor

class MinecraftJarProcessorManagerTest extends Specification {
	def "Cache value matches"() {
		when:
		def specContext = Mock(SpecContext)

		def processor1 = new TestMinecraftJarProcessor(input: "Test1")
		def processor2 = new TestMinecraftJarProcessor(input: "Test2")
		def manager1 = MinecraftJarProcessorManager.create([processor1, processor2], specContext)
		def manager2 = MinecraftJarProcessorManager.create([processor1, processor2], specContext)

		then:
		manager1.jarHash == manager2.jarHash
		manager1.jarHash == "eb6faafa72"
	}

	def "Cache value does not match"() {
		when:
		def specContext = Mock(SpecContext)

		def processor1 = new TestMinecraftJarProcessor(input: "Test1")
		def processor2 = new TestMinecraftJarProcessor(input: "Test2")
		def manager1 = MinecraftJarProcessorManager.create([processor1], specContext)
		def manager2 = MinecraftJarProcessorManager.create([processor1, processor2], specContext)

		then:
		manager1.jarHash != manager2.jarHash
		manager1.jarHash == "a714eb2de6"
		manager2.jarHash == "eb6faafa72"
	}
}
