

package net.fabricmc.loom.decompilers.cache;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.loom.util.FileSystemUtil;

public final class JarWalker {
	private static final Logger LOGGER = LoggerFactory.getLogger(JarWalker.class);

	private JarWalker() {
	}

	public static List<ClassEntry> findClasses(Path jar) throws IOException {
		try (FileSystemUtil.Delegate fs = FileSystemUtil.getJarFileSystem(jar)) {
			return findClasses(fs);
		}
	}

	public static List<ClassEntry> findClasses(FileSystemUtil.Delegate fs) throws IOException {
		List<String> outerClasses = new ArrayList<>();
		Map<String, List<String>> innerClasses = new HashMap<>();

		// Iterate over all the classes in the jar, and store them into the sorted list.
		try (Stream<Path> walk = Files.walk(fs.getRoot())) {
			Iterator<Path> iterator = walk.iterator();

			while (iterator.hasNext()) {
				final Path entry = iterator.next();

				if (!Files.isRegularFile(entry)) {
					continue;
				}

				final String fileName = entry.toString().substring(fs.getRoot().toString().length());

				if (!fileName.endsWith(".class")) {
					continue;
				}

				boolean isInnerClass = fileName.contains("$");

				if (isInnerClass) {
					String outerClassName = fileName.substring(0, fileName.indexOf('$')) + ".class";
					innerClasses.computeIfAbsent(outerClassName, k -> new ArrayList<>()).add(fileName);
				} else {
					outerClasses.add(fileName);
				}
			}
		}

		LOGGER.info("Found {} outer classes and {} inner classes", outerClasses.size(), innerClasses.size());

		Collections.sort(outerClasses);

		List<ClassEntry> classEntries = new ArrayList<>();

		for (String outerClass : outerClasses) {
			List<String> innerClasList = innerClasses.get(outerClass);

			if (innerClasList == null) {
				innerClasList = Collections.emptyList();
			} else {
				Collections.sort(innerClasList);
			}

			ClassEntry classEntry = new ClassEntry(outerClass, Collections.unmodifiableList(innerClasList));
			classEntries.add(classEntry);
		}

		return Collections.unmodifiableList(classEntries);
	}
}
