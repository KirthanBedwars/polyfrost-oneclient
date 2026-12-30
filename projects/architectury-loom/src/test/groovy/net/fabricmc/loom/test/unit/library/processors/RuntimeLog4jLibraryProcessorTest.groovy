

package net.fabricmc.loom.test.unit.library.processors

import net.fabricmc.loom.configuration.providers.minecraft.library.Library
import net.fabricmc.loom.configuration.providers.minecraft.library.LibraryProcessor
import net.fabricmc.loom.configuration.providers.minecraft.library.processors.RuntimeLog4jLibraryProcessor
import net.fabricmc.loom.test.util.PlatformTestUtils

class RuntimeLog4jLibraryProcessorTest extends LibraryProcessorTest {
	def "Make log4j runtime"() {
		when:
		def (original, context) = getLibs("1.19.4", PlatformTestUtils.MAC_OS_X64)
		def processor = new RuntimeLog4jLibraryProcessor(PlatformTestUtils.MAC_OS_X64, context)
		def processed = mockLibraryProcessorManager().processLibraries([processor], original)

		then:
		processor.applicationResult == LibraryProcessor.ApplicationResult.CAN_APPLY

		findLibrary("org.apache.logging.log4j", original).target() == Library.Target.COMPILE
		findLibrary("org.apache.logging.log4j", processed).target() == Library.Target.RUNTIME
	}
}
