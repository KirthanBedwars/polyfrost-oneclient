

package net.fabricmc.loom.test.unit.forge

import java.nio.charset.StandardCharsets

import com.google.gson.JsonParseException
import dev.architectury.loom.metadata.McmodInfo
import spock.lang.Specification

class McmodInfoTest extends Specification {
	private static final String TEST_INPUT = '''[{"modid": "hello"}, {"modid": "world"}]'''
	private static final String BROKEN_INPUT = '''{"modid": "hello"}'''

	def "create from byte[]"() {
		given:
		def bytes = TEST_INPUT.getBytes(StandardCharsets.UTF_8)
		when:
		def mcmodInfo = McmodInfo.of(bytes)
		then:
		mcmodInfo.ids == ['hello', 'world'] as Set
	}

	def "create from String"() {
		when:
		def mcmodInfo = McmodInfo.of(TEST_INPUT)
		then:
		mcmodInfo.ids == ['hello', 'world'] as Set
	}

	def "create from invalid string"() {
		when:
		McmodInfo.of(BROKEN_INPUT)
		then:
		thrown(JsonParseException)
	}
}
