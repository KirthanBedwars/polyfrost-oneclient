

package org.polyfrost.defrost.api.v0.tweak;

import java.nio.file.Path;
import java.util.Set;

/**
 * @since 0.0.1
 */
public interface GameLoader {
    Set<Path> classpath();
    void classpath(Path... paths);
}
