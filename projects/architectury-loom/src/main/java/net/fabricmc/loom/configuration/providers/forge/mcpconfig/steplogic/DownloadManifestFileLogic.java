

package net.fabricmc.loom.configuration.providers.forge.mcpconfig.steplogic;

import java.io.IOException;

import net.fabricmc.loom.configuration.providers.minecraft.MinecraftVersionMeta;

/**
 * Downloads a file from the Minecraft version metadata.
 */
public final class DownloadManifestFileLogic implements StepLogic {
	private final MinecraftVersionMeta.Download download;

	public DownloadManifestFileLogic(MinecraftVersionMeta.Download download) {
		this.download = download;
	}

	@Override
	public void execute(ExecutionContext context) throws IOException {
		context.downloadBuilder(download.url())
				.sha1(download.sha1())
				.downloadPath(context.setOutput("output"));
	}
}
