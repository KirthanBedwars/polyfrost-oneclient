

package net.fabricmc.loom.util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.StandardProtocolFamily;
import java.nio.channels.ServerSocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

final class CurrentPlatform implements Platform {
	static final Platform INSTANCE = new CurrentPlatform();

	private final OperatingSystem operatingSystem;
	private final Architecture architecture;
	private final boolean supportsUnixDomainSockets;
	private final boolean isRaspberryPi;

	private CurrentPlatform() {
		this.operatingSystem = getCurrentOperatingSystem();
		this.architecture = getCurrentArchitecture();
		this.supportsUnixDomainSockets = isUnixDomainSocketsSupported();
		this.isRaspberryPi = getIsRaspberryPi(operatingSystem, architecture);
	}

	private static OperatingSystem getCurrentOperatingSystem() {
		final String osName = System.getProperty("os.name").toLowerCase();

		if (osName.contains("win")) {
			return OperatingSystem.WINDOWS;
		} else if (osName.contains("mac")) {
			return OperatingSystem.MAC_OS;
		} else {
			// Or unknown
			return OperatingSystem.LINUX;
		}
	}

	private static Architecture getCurrentArchitecture() {
		final String arch = System.getProperty("os.arch");
		final boolean is64Bit = arch.contains("64") || arch.startsWith("armv8");
		final boolean isArm = arch.startsWith("arm") || arch.startsWith("aarch64");

		return new Architecture() {
			@Override
			public boolean is64Bit() {
				return is64Bit;
			}

			@Override
			public boolean isArm() {
				return isArm;
			}
		};
	}

	// Requires Unix, or Windows 10 17063 or later. See: https://devblogs.microsoft.com/commandline/af_unix-comes-to-windows/
	private static boolean isUnixDomainSocketsSupported() {
		try (ServerSocketChannel serverChannel = ServerSocketChannel.open(StandardProtocolFamily.UNIX)) {
			return true;
		} catch (UnsupportedOperationException e) {
			return false;
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	/**
	 * Returns true if the current system is a Raspberry Pi running Debian 12 (Bookworm).
	 */
	private static boolean getIsRaspberryPi(OperatingSystem operatingSystem, Architecture architecture) {
		if (operatingSystem != OperatingSystem.LINUX || !architecture.isArm()) {
			return false;
		}

		try {
			final Path releasePath = Paths.get("/etc/os-release");
			final String release = Files.readString(releasePath, StandardCharsets.UTF_8);
			final boolean isDebianBookworm = release.contains("VERSION_CODENAME=bookworm");

			final Path modelPath = Paths.get("/sys/firmware/devicetree/base/model");
			final String model = Files.readString(modelPath, StandardCharsets.UTF_8);
			final boolean isRaspberryPi = model.startsWith("Raspberry Pi");

			return isDebianBookworm && isRaspberryPi;
		} catch (IOException e) {
			return false;
		}
	}

	@Override
	public OperatingSystem getOperatingSystem() {
		return operatingSystem;
	}

	@Override
	public Architecture getArchitecture() {
		return architecture;
	}

	@Override
	public boolean supportsUnixDomainSockets() {
		return supportsUnixDomainSockets;
	}

	@Override
	public boolean isRaspberryPi() {
		return isRaspberryPi;
	}
}
