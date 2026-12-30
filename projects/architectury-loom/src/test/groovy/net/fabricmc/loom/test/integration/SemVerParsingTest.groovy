

package net.fabricmc.loom.test.integration

import spock.lang.Specification
import spock.lang.Unroll

import net.fabricmc.loom.build.nesting.IncludedJarFactory
import net.fabricmc.loom.test.util.GradleProjectTestTrait

class SemVerParsingTest extends Specification implements GradleProjectTestTrait {
	@Unroll
	def "test valid Semantic Versioning strings"() {
		given:
		IncludedJarFactory includedJarFactory = new IncludedJarFactory(null)

		expect:
		includedJarFactory.validSemVer(version) == true

		where:
		version                   | _
		"1.0.0"                   | _
		"2.5.3"                   | _
		"3.0.0-beta.2"            | _
		"4.2.1-alpha+001"         | _
		"5.0.0-rc.1+build.1"      | _
	}

	@Unroll
	def "test non-Semantic Versioning strings"() {
		given:
		IncludedJarFactory includedJarFactory = new IncludedJarFactory(null)

		expect:
		includedJarFactory.validSemVer(version) == false

		where:
		version                   | _
		"1.0"                     | _
		"3.0.0.Beta1-120922-126"  | _
		"3.0.2.Final"             | _
		"4.2.1.4.RELEASE"         | _
	}

	@Unroll
	def "test '.Final' suffixed SemVer"() {
		given:
		IncludedJarFactory includedJarFactory = new IncludedJarFactory(null)

		expect:
		includedJarFactory.getVersion(metadata) == expectedVersion

		where:
		metadata                                                               | expectedVersion
		new IncludedJarFactory.Metadata("group", "name", "1.0.0.Final", null)  | "1.0.0"
		new IncludedJarFactory.Metadata("group", "name", "2.5.3.final", null)  | "2.5.3"
	}
}
