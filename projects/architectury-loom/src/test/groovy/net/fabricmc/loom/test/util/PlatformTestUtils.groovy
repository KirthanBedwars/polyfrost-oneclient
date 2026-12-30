

package net.fabricmc.loom.test.util

import groovy.transform.Immutable

import net.fabricmc.loom.util.Platform

@Immutable
class PlatformTestUtils implements Platform  {
	public static final Platform WINDOWS_X64 = platform(OperatingSystem.WINDOWS, false)
	public static final Platform WINDOWS_ARM64 = platform(OperatingSystem.WINDOWS, true)
	public static final Platform LINUX_X64 = platform(OperatingSystem.LINUX, false)
	public static final Platform LINUX_ARM64 = platform(OperatingSystem.LINUX, true)
	public static final Platform MAC_OS_X64 = platform(OperatingSystem.MAC_OS, false)
	public static final Platform MAC_OS_ARM64 = platform(OperatingSystem.MAC_OS, true)
	public static final List<Platform> ALL = [
		WINDOWS_X64,
		WINDOWS_ARM64,
		LINUX_X64,
		LINUX_ARM64,
		MAC_OS_X64,
		MAC_OS_ARM64
	]

	private static Platform platform(OperatingSystem operatingSystem, boolean isArm = false, boolean is64Bit = true) {
		new PlatformTestUtils(operatingSystem: operatingSystem, architecture: new TestArchitecture(is64Bit: is64Bit, isArm: isArm), supportsUnixDomainSockets: true)
	}

	OperatingSystem operatingSystem
	TestArchitecture architecture
	boolean supportsUnixDomainSockets

	@Override
	boolean supportsUnixDomainSockets() {
		supportsUnixDomainSockets
	}

	@Override
	boolean isRaspberryPi() {
		return false
	}

	@Immutable
	static class TestArchitecture implements Architecture {
		boolean is64Bit
		boolean isArm

		@Override
		boolean is64Bit() {
			is64Bit
		}

		@Override
		boolean isArm() {
			isArm
		}
	}
}
