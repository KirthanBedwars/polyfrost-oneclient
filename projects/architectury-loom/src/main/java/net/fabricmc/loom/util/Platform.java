

package net.fabricmc.loom.util;

public interface Platform {
	Platform CURRENT = CurrentPlatform.INSTANCE;

	enum OperatingSystem {
		WINDOWS,
		MAC_OS,
		LINUX; // Or Unknown

		public boolean isWindows() {
			return this == WINDOWS;
		}

		public boolean isMacOS() {
			return this == MAC_OS;
		}

		public boolean isLinux() {
			return this == LINUX;
		}
	}

	OperatingSystem getOperatingSystem();

	interface Architecture {
		boolean is64Bit();

		boolean isArm();
	}

	Architecture getArchitecture();

	boolean supportsUnixDomainSockets();

	boolean isRaspberryPi();
}
