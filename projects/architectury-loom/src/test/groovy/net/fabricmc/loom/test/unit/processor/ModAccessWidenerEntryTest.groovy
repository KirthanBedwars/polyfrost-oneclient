

package net.fabricmc.loom.test.unit.processor

import spock.lang.Specification

import net.fabricmc.loom.configuration.accesswidener.ModAccessWidenerEntry
import net.fabricmc.loom.util.fmj.FabricModJson
import net.fabricmc.loom.util.fmj.ModEnvironment

class ModAccessWidenerEntryTest extends Specification {
	def "read local mod"() {
		given:
		def mod = Mock(FabricModJson.Mockable)
		mod.getClassTweakers() >> ["test.accesswidener": ModEnvironment.UNIVERSAL]
		mod.hashCode() >> 0

		when:
		def entries = ModAccessWidenerEntry.readAll(mod, true)
		then:
		entries.size() == 1
		def entry = entries[0]

		entry.path() == "test.accesswidener"
		entry.environment() == ModEnvironment.UNIVERSAL
		entry.transitiveOnly()
		entry.hashCode() == -1218981396
	}
}
