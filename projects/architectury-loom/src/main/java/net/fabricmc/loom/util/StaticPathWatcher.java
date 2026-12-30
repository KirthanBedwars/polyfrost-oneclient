

package net.fabricmc.loom.util;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.HashMap;
import java.util.Map;

public final class StaticPathWatcher {
	public static final StaticPathWatcher INSTANCE = new StaticPathWatcher();

	private final Map<Path, Boolean> changeCache = new HashMap<>();
	private final WatchService service;
	private final Map<Path, WatchKey> pathsObserved = new HashMap<>();

	private StaticPathWatcher() {
		try {
			service = FileSystems.getDefault().newWatchService();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public boolean hasFileChanged(Path filePath) {
		if (!Files.exists(filePath)) {
			return true;
		}

		WatchKey key;

		while ((key = service.poll()) != null) {
			for (WatchEvent<?> event : key.pollEvents()) {
				Object ctx = event.context();

				if (ctx instanceof Path path) {
					changeCache.put(path.toAbsolutePath(), true);
				}
			}
		}

		filePath = filePath.toAbsolutePath();
		Path parentPath = filePath.getParent();

		if (changeCache.containsKey(filePath)) {
			return true;
		} else {
			if (!pathsObserved.containsKey(parentPath)) {
				try {
					pathsObserved.put(parentPath, parentPath.register(service, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.ENTRY_DELETE));

					return true;
				} catch (IOException e) {
					throw new RuntimeException(e);
				}
			} else {
				return false;
			}
		}
	}
}
