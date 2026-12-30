

package net.fabricmc.loom.test.unit

import java.nio.file.Files
import java.nio.file.Path

import spock.lang.Specification

import net.fabricmc.loom.test.util.ZipTestUtils
import net.fabricmc.loom.util.AsyncZipProcessor
import net.fabricmc.loom.util.ZipUtils

class AsyncZipProcessorTest extends Specification {
	def "process async"() {
		given:
		def inputZip = ZipTestUtils.createZip(createEntries())
		def outputZip = ZipTestUtils.createZip(Collections.emptyMap())
		Files.delete(outputZip)

		when:
		// Process the input zip asynchronously, converting all entries to uppercase
		AsyncZipProcessor.processEntries(inputZip, outputZip) { Path inputEntry, Path outputEntry ->
			def str = Files.readString(inputEntry)
			Files.writeString(outputEntry, str.toUpperCase())
		}

		then:
		ZipUtils.unpack(outputZip, "file1.txt") == "FILE1".bytes
		ZipUtils.unpack(outputZip, "file500.txt") == "FILE500".bytes
		ZipUtils.unpack(outputZip, "file800.txt") == "FILE800".bytes
	}

	def "re throws"() {
		given:
		def inputZip = ZipTestUtils.createZip(createEntries())
		def outputZip = ZipTestUtils.createZip(Collections.emptyMap())
		Files.delete(outputZip)

		when:
		AsyncZipProcessor.processEntries(inputZip, outputZip) { Path inputEntry, Path outputEntry ->
			throw new IOException("Test exception")
		}

		then:
		thrown(IOException)
	}

	Map<String, String> createEntries(int count = 10000) {
		Map<String, String> entries = [:]
		for (int i = 0; i < count; i++) {
			entries.put("file" + i + ".txt", "file$i")
		}
		return entries
	}
}
