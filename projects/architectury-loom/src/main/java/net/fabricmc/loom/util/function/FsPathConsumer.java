

package net.fabricmc.loom.util.function;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Path;

/**
 * Consumes two file systems and corresponding path objects.
 *
 */
@FunctionalInterface
public interface FsPathConsumer {
	void accept(FileSystem sourceFs, FileSystem targetFs, Path sourcePath, Path targetPath) throws IOException;
}
