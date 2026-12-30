

package net.fabricmc.loom.configuration.providers.mappings.mojmap;

import java.io.UncheckedIOException;
import java.nio.file.Path;

import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.spec.MappingsSpec;
import net.fabricmc.loom.configuration.providers.minecraft.MinecraftVersionMeta;
import net.fabricmc.loom.util.download.DownloadException;

public record MojangMappingsSpec(SilenceLicenseOption silenceLicense, boolean nameSyntheticMembers) implements MappingsSpec<MojangMappingLayer> {
	// Keys in dependency manifest
	private static final String MANIFEST_CLIENT_MAPPINGS = "client_mappings";
	private static final String MANIFEST_SERVER_MAPPINGS = "server_mappings";

	public MojangMappingsSpec(SilenceLicenseSupplier supplier, boolean nameSyntheticMembers) {
		this(new SilenceLicenseOption(supplier), nameSyntheticMembers);
	}

	public MojangMappingsSpec(boolean nameSyntheticMembers) {
		this(() -> false, nameSyntheticMembers);
	}

	@FunctionalInterface
	public interface SilenceLicenseSupplier {
		boolean isSilent();
	}

	public record SilenceLicenseOption(SilenceLicenseSupplier supplier) {
		public boolean isSilent() {
			return supplier.isSilent();
		}

		@Override
		public boolean equals(Object o) {
			if (this == o) return true;
			if (!(o instanceof SilenceLicenseOption that)) return false;
			return isSilent() == that.isSilent();
		}

		@Override
		public int hashCode() {
			return Boolean.hashCode(isSilent());
		}

		@Override
		public String toString() {
			return isSilent() + "";
		}
	}

	@Override
	public MojangMappingLayer createLayer(MappingContext context) {
		final MinecraftVersionMeta versionInfo = context.minecraftProvider().getVersionInfo();
		final MinecraftVersionMeta.Download clientDownload = versionInfo.download(MANIFEST_CLIENT_MAPPINGS);
		final MinecraftVersionMeta.Download serverDownload = versionInfo.download(MANIFEST_SERVER_MAPPINGS);

		if (clientDownload == null) {
			throw new RuntimeException("Failed to find official mojang mappings for " + context.minecraftVersion());
		}

		final Path clientMappings = context.workingDirectory("mojang").resolve("client.txt");
		final Path serverMappings = context.workingDirectory("mojang").resolve("server.txt");

		try {
			context.download(clientDownload.url())
					.sha1(clientDownload.sha1())
					.downloadPath(clientMappings);

			context.download(serverDownload.url())
					.sha1(serverDownload.sha1())
					.downloadPath(serverMappings);
		} catch (DownloadException e) {
			throw new UncheckedIOException("Failed to download mappings", e);
		}

		return new MojangMappingLayer(
				context.minecraftVersion(),
				clientMappings,
				serverMappings,
				nameSyntheticMembers(),
				context.getLogger(),
				silenceLicense()
		);
	}
}
