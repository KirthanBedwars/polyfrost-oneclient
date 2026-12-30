

package net.fabricmc.loom.configuration.providers.forge.mcpconfig;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.gradle.api.Project;

import net.fabricmc.loom.configuration.DependencyInfo;
import net.fabricmc.loom.configuration.providers.forge.DependencyProvider;
import net.fabricmc.loom.util.Constants;
import net.fabricmc.loom.util.DeletingFileVisitor;
import net.fabricmc.loom.util.ZipUtils;

public class McpConfigProvider extends DependencyProvider {
	private Path mcp;
	private Path configJson;
	private Path unpacked;
	private McpConfigData data;

	public McpConfigProvider(Project project) {
		super(project);
	}

	@Override
	public void provide(DependencyInfo dependency) throws Exception {
		init(dependency.getDependency().getVersion());

		if (getExtension().isLegacyForge()) {
			//CHECKSTYLE:OFF
			String json = """
{
  "version": "$version",
  "data": {
    "mappings": "TODO mappings"
  },
  "steps": {
    "joined": [
      {
        "type": "downloadClient"
      },
      {
        "type": "downloadServer"
      },
      {
        "name": "rename",
        "type": "downloadManifest"
      }
    ]
  },
  "functions": {}
}
					""".replace("$version", Objects.requireNonNull(dependency.getDependency().getVersion()));
			//CHECKSTYLE:ON

			data = McpConfigData.fromJson(new Gson().fromJson(json, JsonObject.class));
			return;
		}

		Path mcpZip = dependency.resolveFile().orElseThrow(() -> new RuntimeException("Could not resolve MCPConfig")).toPath();

		if (!Files.exists(mcp) || !Files.exists(unpacked) || refreshDeps()) {
			Files.copy(mcpZip, mcp, StandardCopyOption.REPLACE_EXISTING);

			// Delete existing files
			if (Files.exists(unpacked)) {
				Files.walkFileTree(unpacked, new DeletingFileVisitor());
			}

			Files.createDirectory(unpacked);
			ZipUtils.unpackAll(mcp, unpacked);
		}

		JsonObject json;

		try (Reader reader = Files.newBufferedReader(configJson)) {
			json = new Gson().fromJson(reader, JsonObject.class);
		}

		data = McpConfigData.fromJson(json);
	}

	private void init(String version) {
		String mcpName = getExtension().isNeoForge() ? "neoform" : "mcp";
		Path dir = getMinecraftProvider().dir(mcpName + "/" + version).toPath();
		mcp = dir.resolve("mcp.zip");
		unpacked = dir.resolve("unpacked");
		configJson = unpacked.resolve("config.json");
	}

	public Path getMappings() {
		return unpacked.resolve(getMappingsPath());
	}

	public Path getUnpackedZip() {
		return unpacked;
	}

	public Path getMcp() {
		return mcp;
	}

	public boolean isOfficial() {
		return data.official();
	}

	public String getMappingsPath() {
		return data.mappingsPath();
	}

	@Override
	public String getTargetConfig() {
		return Constants.Configurations.MCP_CONFIG;
	}

	public McpConfigData getData() {
		return data;
	}
}
