

package org.polyfrost.defrost;

import org.polyfrost.defrost.api.v0.tweak.GameLoader;

import java.nio.file.Path;
import java.util.Collections;
import java.util.Set;

/**
 * @since 0.0.1
 */
public class DefrostLoaderImpl implements GameLoader {
    @Override
    public Set<Path> classpath() {
        return Collections.emptySet();
    }

    @Override
    public void classpath(Path... paths) {

    }
}
