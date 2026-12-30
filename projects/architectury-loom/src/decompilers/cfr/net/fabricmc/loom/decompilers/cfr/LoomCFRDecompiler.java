

package net.fabricmc.loom.decompilers.cfr;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

import org.benf.cfr.reader.Driver;
import org.benf.cfr.reader.state.ClassFileSourceImpl;
import org.benf.cfr.reader.state.DCCommonState;
import org.benf.cfr.reader.util.AnalysisType;
import org.benf.cfr.reader.util.getopt.Options;
import org.benf.cfr.reader.util.getopt.OptionsImpl;
import org.benf.cfr.reader.util.output.SinkDumperFactory;

import net.fabricmc.loom.decompilers.LoomInternalDecompiler;

public final class LoomCFRDecompiler implements LoomInternalDecompiler {
	private static final Map<String, String> DECOMPILE_OPTIONS = Map.of(
			"renameillegalidents", "true",
			"trackbytecodeloc", "true",
			"comments", "false"
	);

	@Override
	public void decompile(LoomInternalDecompiler.Context context) {
		Path compiledJar = context.compiledJar();

		final String path = compiledJar.toAbsolutePath().toString();
		final Map<String, String> allOptions = new HashMap<>(DECOMPILE_OPTIONS);
		allOptions.putAll(context.options());

		final Options options = OptionsImpl.getFactory().create(allOptions);

		ClassFileSourceImpl classFileSource = new ClassFileSourceImpl(options);

		for (Path library : context.libraries()) {
			classFileSource.addJarContent(library.toAbsolutePath().toString(), AnalysisType.JAR);
		}

		classFileSource.informAnalysisRelativePathDetail(null, null);

		DCCommonState state = new DCCommonState(options, classFileSource);

		if (context.javaDocs() != null) {
			state = new DCCommonState(state, new CFRObfuscationMapping(context.javaDocs()));
		}

		final Manifest manifest = new Manifest();
		manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");

		Map<String, Map<Integer, Integer>> lineMap;

		try (JarOutputStream outputStream = new JarOutputStream(Files.newOutputStream(context.sourcesDestination()), manifest)) {
			CFRSinkFactory cfrSinkFactory = new CFRSinkFactory(outputStream, context.logger());
			SinkDumperFactory dumperFactory = new SinkDumperFactory(cfrSinkFactory, options);

			Driver.doJar(state, path, AnalysisType.JAR, dumperFactory);

			lineMap = cfrSinkFactory.getLineMap();
		} catch (IOException e) {
			throw new UncheckedIOException("Failed to decompile", e);
		}

		writeLineMap(context.linemapDestination(), lineMap);
	}

	private void writeLineMap(Path output, Map<String, Map<Integer, Integer>> lineMap) {
		try (Writer writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
			for (Map.Entry<String, Map<Integer, Integer>> classEntry : lineMap.entrySet()) {
				final String name = classEntry.getKey().replace(".", "/");

				final Map<Integer, Integer> mapping = classEntry.getValue();

				int maxLine = 0;
				int maxLineDest = 0;
				StringBuilder builder = new StringBuilder();

				for (Map.Entry<Integer, Integer> mappingEntry : mapping.entrySet()) {
					final int src = mappingEntry.getKey();
					final int dst = mappingEntry.getValue();

					maxLine = Math.max(maxLine, src);
					maxLineDest = Math.max(maxLineDest, dst);

					builder.append("\t").append(src).append("\t").append(dst).append("\n");
				}

				writer.write(String.format(Locale.ENGLISH, "%s\t%d\t%d\n", name, maxLine, maxLineDest));
				writer.write(builder.toString());
				writer.write("\n");
			}
		} catch (IOException e) {
			throw new UncheckedIOException("Failed to write line map", e);
		}
	}
}
