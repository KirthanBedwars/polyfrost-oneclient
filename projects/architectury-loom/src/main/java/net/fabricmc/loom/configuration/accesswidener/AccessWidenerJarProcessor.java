

package net.fabricmc.loom.configuration.accesswidener;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.inject.Inject;

import org.gradle.api.file.RegularFileProperty;
import org.jetbrains.annotations.Nullable;

import net.fabricmc.accesswidener.AccessWidener;
import net.fabricmc.loom.api.mappings.layered.MappingsNamespace;
import net.fabricmc.loom.api.processor.MinecraftJarProcessor;
import net.fabricmc.loom.api.processor.ProcessorContext;
import net.fabricmc.loom.api.processor.SpecContext;
import net.fabricmc.loom.util.LazyCloseable;
import net.fabricmc.loom.util.fmj.FabricModJson;
import net.fabricmc.loom.util.fmj.ModEnvironment;
import net.fabricmc.tinyremapper.TinyRemapper;

public class AccessWidenerJarProcessor implements MinecraftJarProcessor<AccessWidenerJarProcessor.Spec> {
	private final String name;
	private final boolean includeTransitive;
	private final RegularFileProperty localAccessWidenerProperty;

	@Inject
	public AccessWidenerJarProcessor(String name, boolean includeTransitive, RegularFileProperty localAccessWidenerProperty) {
		this.name = name;
		this.includeTransitive = includeTransitive;
		this.localAccessWidenerProperty = localAccessWidenerProperty;
	}

	@Override
	public @Nullable AccessWidenerJarProcessor.Spec buildSpec(SpecContext context) {
		List<AccessWidenerEntry> accessWideners = new ArrayList<>();

		if (localAccessWidenerProperty.isPresent()) {
			Path path = localAccessWidenerProperty.get().getAsFile().toPath();

			if (Files.notExists(path)) {
				throw new UncheckedIOException(new FileNotFoundException("Could not find access widener file at {%s}".formatted(path)));
			}

			// Add the access widener specified in the extension
			accessWideners.add(LocalAccessWidenerEntry.create(path));
		}

		/* Uncomment to read all access wideners from local mods.

		for (FabricModJson fabricModJson : context.localMods()) {
			accessWideners.addAll(ModAccessWidenerEntry.readAll(fabricModJson, false));
		}

		 */

		if (includeTransitive) {
			for (FabricModJson fabricModJson : context.modDependencies()) {
				accessWideners.addAll(ModAccessWidenerEntry.readAll(fabricModJson, true));
			}
		}

		if (accessWideners.isEmpty()) {
			return null;
		}

		return new Spec(accessWideners.stream().sorted(Comparator.comparing(AccessWidenerEntry::getSortKey)).toList());
	}

	@Override
	public String getName() {
		return name;
	}

	public record Spec(List<AccessWidenerEntry> accessWideners) implements MinecraftJarProcessor.Spec {
		List<AccessWidenerEntry> accessWidenersForContext(ProcessorContext context) {
			return accessWideners.stream()
					.filter(entry -> isSupported(entry.environment(), context))
					.toList();
		}

		private static boolean isSupported(ModEnvironment modEnvironment, ProcessorContext context) {
			if (context.isMerged()) {
				// All envs are supported wth a merged jar
				return true;
			}

			if (context.includesClient() && modEnvironment.isClient()) {
				return true;
			}

			if (context.includesServer() && modEnvironment.isServer()) {
				return true;
			}

			// Universal supports all jars
			return modEnvironment == ModEnvironment.UNIVERSAL;
		}
	}

	@Override
	public void processJar(Path jar, AccessWidenerJarProcessor.Spec spec, ProcessorContext context) throws IOException {
		final List<AccessWidenerEntry> accessWideners = spec.accessWidenersForContext(context);

		final var accessWidener = new AccessWidener();

		try (LazyCloseable<TinyRemapper> remapper = context.createRemapper(MappingsNamespace.INTERMEDIARY, MappingsNamespace.NAMED)) {
			for (AccessWidenerEntry widener : accessWideners) {
				widener.read(accessWidener, remapper);
			}
		}

		AccessWidenerTransformer transformer = new AccessWidenerTransformer(accessWidener);
		transformer.apply(jar);
	}

	@Override
	public @Nullable MappingsProcessor<Spec> processMappings() {
		return TransitiveAccessWidenerMappingsProcessor.INSTANCE;
	}
}
