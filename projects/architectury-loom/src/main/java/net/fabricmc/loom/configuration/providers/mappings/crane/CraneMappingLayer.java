

package net.fabricmc.loom.configuration.providers.mappings.crane;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import net.fabricmc.loom.api.mappings.layered.MappingLayer;
import net.fabricmc.loom.util.FileSystemUtil;
import net.fabricmc.mappingio.MappingVisitor;
import net.fabricmc.mappingio.format.tiny.Tiny2FileReader;

public record CraneMappingLayer(Path craneJar) implements MappingLayer {
	private static final String TINY_FILE_NAME = "crane.tiny";

	@Override
	public void visit(MappingVisitor visitor) throws IOException {
		try (FileSystemUtil.Delegate fs = FileSystemUtil.getJarFileSystem(craneJar(), false)) {
			try (BufferedReader reader = Files.newBufferedReader(fs.get().getPath(TINY_FILE_NAME), StandardCharsets.UTF_8)) {
				Tiny2FileReader.read(reader, visitor);
			}
		}
	}
}
