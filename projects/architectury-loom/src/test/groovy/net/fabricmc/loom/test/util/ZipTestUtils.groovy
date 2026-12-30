

package net.fabricmc.loom.test.util

import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.util.jar.Attributes
import java.util.jar.Manifest

import net.fabricmc.loom.util.FileSystemUtil

class ZipTestUtils {
	static Path createZip(Map<String, String> entries) {
		return createZipFromBytes(entries.collectEntries { k, v ->
			[
				k,
				v.getBytes(StandardCharsets.UTF_8)
			]
		})
	}

	static Path createZipFromBytes(Map<String, byte[]> entries) {
		def file = Files.createTempFile("loom-test", ".zip")
		Files.delete(file)

		FileSystemUtil.getJarFileSystem(file, true).withCloseable { zip ->
			entries.forEach { path, value ->
				def fsPath = zip.getPath(path)
				def fsPathParent = fsPath.getParent()
				if (fsPathParent != null) Files.createDirectories(fsPathParent)
				Files.write(fsPath, value)
			}
		}

		return file
	}

	static String manifest(String key, String value) {
		return manifest(Map.of(key, value))
	}

	static String manifest(Map<String, String> entries) {
		def manifest = new Manifest()
		manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0")
		entries.forEach { key, value ->
			manifest.getMainAttributes().putValue(key, value)
		}

		def out = new ByteArrayOutputStream()
		manifest.write(out)
		return out.toString(StandardCharsets.UTF_8)
	}
}
