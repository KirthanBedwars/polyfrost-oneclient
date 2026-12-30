

package org.polyfrost.defrost.api.v0.tweak;

import java.nio.file.Path;
import java.util.List;

/**
 * @since 0.0.1
 */
public interface GameLauncher {
    Path launchDirectory();
    void launchDirectory(Path newLaunchDirectory);

    String mainClass();
    void mainClass(String mainClass);

    List<String> launchArguments();
    void launchArguments(String... args);

    GameLoader loader();
}
