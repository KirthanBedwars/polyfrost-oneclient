

package net.fabricmc.loom.test.unit.library

import net.fabricmc.loom.configuration.providers.minecraft.library.Library
import net.fabricmc.loom.configuration.providers.minecraft.library.LibraryProcessorManager
import net.fabricmc.loom.configuration.providers.minecraft.library.processors.RuntimeLog4jLibraryProcessor
import net.fabricmc.loom.test.unit.library.processors.LibraryProcessorTest
import net.fabricmc.loom.test.util.GradleTestUtil
import net.fabricmc.loom.test.util.PlatformTestUtils

class LibraryProcessorManagerTest extends LibraryProcessorTest {
	// A test to ensure that we can add macOS ARM64 support on an unsupported version
	def "macOS arm64"() {
		when:
		def platform = PlatformTestUtils.MAC_OS_ARM64
		def (original, context) = getLibs("1.18.2", platform)
		def processed = new LibraryProcessorManager(platform, GradleTestUtil.mockRepositoryHandler()).processLibraries(original, context)

		then:
		// Test to make sure that we compile against the original version
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.COMPILE }.version() == "3.2.1"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.COMPILE }.version() == "3.2.1"
		// And at runtime we have the new version.
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.RUNTIME }.version() == "3.3.2"

		// Test to make sure that the natives were upgraded.
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.version() == "3.2.1"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.version() == "3.3.2"

		// Test to make sure that the natives were replaced.
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.classifier() == "natives-macos"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.classifier() == "natives-macos-arm64"
	}

	// Test to make sure that we dont upgrade LWJGL on an x64 mac
	def "macOS x64"() {
		when:
		def platform = PlatformTestUtils.MAC_OS_X64
		def (original, context) = getLibs("1.18.2", platform)
		def processed = new LibraryProcessorManager(platform, GradleTestUtil.mockRepositoryHandler()).processLibraries(original, context)

		then:
		// Test to make sure that we compile against the original version
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.COMPILE }.version() == "3.2.1"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.COMPILE }.version() == "3.2.1"
		// Make sure that there isn't a runtime library
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.RUNTIME } == null

		// Test to make sure that the natives were not upgraded.
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.version() == "3.2.1"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.version() == "3.2.1"

		// Test to make sure that the natives were not replaced.
		original.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.classifier() == "natives-macos"
		processed.find { it.is("org.lwjgl:lwjgl-glfw") && it.target() == Library.Target.NATIVES }.classifier() == "natives-macos"
	}

	def "runtime log4j"() {
		when:
		def platform = PlatformTestUtils.WINDOWS_X64
		def (original, context) = getLibs("1.19.2", platform)
		def processed = new LibraryProcessorManager(platform, GradleTestUtil.mockRepositoryHandler(), LibraryProcessorManager.DEFAULT_LIBRARY_PROCESSORS, [
			RuntimeLog4jLibraryProcessor.class.simpleName
		]).processLibraries(original, context)

		then:
		original.find { it.is("org.apache.logging.log4j") && it.target() == Library.Target.COMPILE } != null

		processed.find { it.is("org.apache.logging.log4j") && it.target() == Library.Target.RUNTIME } != null
		processed.find { it.is("org.apache.logging.log4j") && it.target() == Library.Target.COMPILE } == null
	}
}
