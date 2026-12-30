

package net.fabricmc.loom.test.unit

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.util.Strings

class StringsTest extends Specification {
	@Unroll
	def "capitalize '#input'"() {
		when:
		def result = Strings.capitalize(input)
		then:
		result == expected

		where:
		input | expected
		'' | ''
		' \n ' | ' \n '
		'world' | 'World'
		'helloWorld' | 'HelloWorld'
		'\u00E4mp\u00E4ri' | '\u00C4mp\u00E4ri'
	}
}
