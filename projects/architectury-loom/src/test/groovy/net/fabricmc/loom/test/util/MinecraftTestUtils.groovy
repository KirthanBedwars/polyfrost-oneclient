

package net.fabricmc.loom.test.util

import java.time.Duration

import com.google.gson.Gson
import com.google.gson.GsonBuilder

import net.fabricmc.loom.configuration.providers.minecraft.ManifestVersion
import net.fabricmc.loom.configuration.providers.minecraft.MinecraftVersionMeta
import net.fabricmc.loom.test.LoomTestConstants
import net.fabricmc.loom.util.Constants
import net.fabricmc.loom.util.download.Download

class MinecraftTestUtils {
	private static final File TEST_DIR = new File(LoomTestConstants.TEST_DIR, "minecraft")
	public static final Gson GSON = new GsonBuilder().create()

	static MinecraftVersionMeta getVersionMeta(String id) {
		def versionManifest = download(Constants.VERSION_MANIFESTS, "version_manifest.json")
		def manifest = GSON.fromJson(versionManifest, ManifestVersion.class)
		def version = manifest.versions().find { it.id == id }

		def metaJson = download(version.url, "${id}.json")
		GSON.fromJson(metaJson, MinecraftVersionMeta.class)
	}

	static String download(String url, String name) {
		Download.create(url)
				.maxAge(Duration.ofDays(31))
				.downloadString(new File(TEST_DIR, name).toPath())
	}
}
