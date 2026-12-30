

package net.fabricmc.loom.build.nesting;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.gradle.api.UncheckedIOException;
import org.slf4j.Logger;

import net.fabricmc.loom.LoomGradlePlugin;
import net.fabricmc.loom.build.nesting.IncludedJarFactory.NestedFile;
import net.fabricmc.loom.util.ModPlatform;
import net.fabricmc.loom.util.Pair;
import net.fabricmc.loom.util.ZipUtils;
import net.fabricmc.loom.util.fmj.FabricModJsonFactory;

public class JarNester {
	public static void nestJars(Collection<File> jars, List<NestedFile> forgeJars, File modJar, ModPlatform platform, Logger logger) {
		if (jars.isEmpty()) {
			logger.debug("Nothing to nest into " + modJar.getName());
			return;
		}

		Preconditions.checkArgument(FabricModJsonFactory.isNestableModJar(modJar, platform), "Cannot nest jars into none mod jar " + modJar.getName());

		try {
			ZipUtils.add(modJar.toPath(), jars.stream().map(file -> {
				try {
					return new Pair<>("META-INF/jars/" + file.getName(), Files.readAllBytes(file.toPath()));
				} catch (IOException e) {
					throw new UncheckedIOException(e);
				}
			}).collect(Collectors.toList()));

			if (platform.isForgeLike()) {
				handleForgeJarJar(forgeJars, modJar, logger);
				return;
			}

			int count = ZipUtils.transformJson(JsonObject.class, modJar.toPath(), Stream.of(platform == ModPlatform.FABRIC ? new Pair<>("fabric.mod.json", json -> {
				JsonArray nestedJars = json.getAsJsonArray("jars");

				if (nestedJars == null || !json.has("jars")) {
					nestedJars = new JsonArray();
				}

				for (File file : jars) {
					String nestedJarPath = "META-INF/jars/" + file.getName();
					Preconditions.checkArgument(FabricModJsonFactory.isNestableModJar(file, platform), "Cannot nest none mod jar: " + file.getName());

					for (JsonElement nestedJar : nestedJars) {
						JsonObject jsonObject = nestedJar.getAsJsonObject();

						if (jsonObject.has("file") && jsonObject.get("file").getAsString().equals(nestedJarPath)) {
							throw new IllegalStateException("Cannot nest 2 jars at the same path: " + nestedJarPath);
						}
					}

					JsonObject jsonObject = new JsonObject();
					jsonObject.addProperty("file", nestedJarPath);
					nestedJars.add(jsonObject);

					logger.debug("Nested " + nestedJarPath + " into " + modJar.getName());
				}

				json.add("jars", nestedJars);

				return json;
			}) : platform == ModPlatform.QUILT ? new Pair<>("quilt.mod.json", json -> {
				JsonObject loader;

				if (json.has("quilt_loader")) {
					loader = json.getAsJsonObject("quilt_loader");
				} else {
					json.add("quilt_loader", loader = new JsonObject());
				}

				JsonArray nestedJars = loader.getAsJsonArray("jars");

				if (nestedJars == null || !loader.has("jars")) {
					nestedJars = new JsonArray();
				}

				for (File file : jars) {
					String nestedJarPath = "META-INF/jars/" + file.getName();
					Preconditions.checkArgument(FabricModJsonFactory.isNestableModJar(file, platform), "Cannot nest none mod jar: " + file.getName());

					for (JsonElement nestedJar : nestedJars) {
						String nestedJarString = nestedJar.getAsString();

						if (nestedJarPath.equals(nestedJarString)) {
							throw new IllegalStateException("Cannot nest 2 jars at the same path: " + nestedJarString);
						}
					}

					nestedJars.add(nestedJarPath);

					logger.debug("Nested " + nestedJarPath + " into " + modJar.getName());
				}

				loader.add("jars", nestedJars);

				return json;
			}) : null));

			Preconditions.checkState(count > 0, "Failed to transform fabric.mod.json");
		} catch (IOException e) {
			throw new java.io.UncheckedIOException("Failed to nest jars into " + modJar.getName(), e);
		}
	}

	private static void handleForgeJarJar(List<NestedFile> forgeJars, File modJar, Logger logger) throws IOException {
		JsonObject json = new JsonObject();
		JsonArray nestedJars = new JsonArray();

		for (NestedFile nestedFile : forgeJars) {
			IncludedJarFactory.Metadata metadata = nestedFile.metadata();
			File file = nestedFile.file();
			String nestedJarPath = "META-INF/jars/" + file.getName();

			for (JsonElement nestedJar : nestedJars) {
				JsonObject jsonObject = nestedJar.getAsJsonObject();

				if (jsonObject.has("path") && jsonObject.get("path").getAsString().equals(nestedJarPath)) {
					throw new IllegalStateException("Cannot nest 2 jars at the same path: " + nestedJarPath);
				}
			}

			JsonObject jsonObject = new JsonObject();
			JsonObject identifierObject = new JsonObject();
			JsonObject versionObject = new JsonObject();
			identifierObject.addProperty("group", metadata.group());
			identifierObject.addProperty("artifact", metadata.name());
			versionObject.addProperty("range", "[" + metadata.version() + ",)");
			versionObject.addProperty("artifactVersion", metadata.version());
			jsonObject.add("identifier", identifierObject);
			jsonObject.add("version", versionObject);
			jsonObject.addProperty("path", nestedJarPath);
			nestedJars.add(jsonObject);

			logger.debug("Nested " + nestedJarPath + " into " + modJar.getName());
		}

		json.add("jars", nestedJars);

		ZipUtils.add(modJar.toPath(), "META-INF/jarjar/metadata.json", LoomGradlePlugin.GSON.toJson(json));
	}
}
