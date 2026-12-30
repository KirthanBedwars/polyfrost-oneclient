

package net.fabricmc.loom.test.unit.forge

import java.nio.file.Files
import java.nio.file.Path

import spock.lang.Specification
import spock.lang.TempDir

import net.fabricmc.loom.util.srg.ForgeMappingsMerger
import net.fabricmc.mappingio.MappingUtil
import net.fabricmc.mappingio.format.MappingFormat
import net.fabricmc.mappingio.format.tiny.Tiny2FileWriter

class SrgMergerTest extends Specification {
	@TempDir
	Path mappingsDir

	def "test with proguard extras"() {
		def output = mappingsDir.resolve("output.tiny")
		def expected = readTestData("expectedOutput.tiny")
		def proguardInput = extractTempFile("proguard.txt")
		def extraMappings = new ForgeMappingsMerger.ExtraMappings(proguardInput, MappingFormat.PROGUARD_FILE, MappingUtil.NS_TARGET_FALLBACK, MappingUtil.NS_SOURCE_FALLBACK)

		when:
		merge(extraMappings, output)

		then:
		Files.readAllLines(output) == expected
	}

	def "test with srg extras"() {
		def output = mappingsDir.resolve("output.tiny")
		def expected = readTestData("expectedOutput.tiny")
		def extraInput = extractTempFile("extraInput.tsrg")
		def extraMappings = ForgeMappingsMerger.ExtraMappings.ofMojmapTsrg(extraInput)

		when:
		merge(extraMappings, output)

		then:
		Files.readAllLines(output) == expected
	}

	private def merge(ForgeMappingsMerger.ExtraMappings extraMappings, Path output) {
		def srgInput = extractTempFile("srgInput.tsrg")
		def tinyInput = extractTempFile("tinyInput.tiny")

		new Tiny2FileWriter(Files.newBufferedWriter(output), false).withCloseable { writer ->
			ForgeMappingsMerger.mergeSrg(srgInput, tinyInput, extraMappings, true).accept(writer)
		}
	}

	private InputStream openTestDataStream(String path) {
		return getClass().getResourceAsStream("/forge/testSrg/$path")
	}

	private List<String> readTestData(String path) {
		openTestDataStream(path).withCloseable { input ->
			assert input != null
			return input.readLines()
		}
	}

	private Path extractTempFile(String path) {
		def output = mappingsDir.resolve(path)

		openTestDataStream(path).withCloseable { input ->
			assert input != null
			Files.copy(input, output)
		}

		return output
	}
}
