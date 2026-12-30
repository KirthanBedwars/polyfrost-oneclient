

package net.fabricmc.loom.test.unit

import org.gradle.api.Project
import spock.lang.Specification

import net.fabricmc.loom.util.Checksum

class ChecksumTest extends Specification {
	def "project hash"() {
		given:
		def project = Mock(Project)
		project.getPath() >> path
		project.getProjectDir() >> new File(dir)

		when:
		def hash = Checksum.projectHash(project)

		then:
		!hash.empty

		where:
		path   | dir
		":"    | "C://mod"
		":sub" | "/Users/test/Documents/modding/fabric-loom"
	}
}
