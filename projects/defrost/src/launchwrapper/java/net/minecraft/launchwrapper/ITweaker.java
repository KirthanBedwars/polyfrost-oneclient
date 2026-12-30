

package net.minecraft.launchwrapper;

import java.io.File;
import java.util.List;

/**
 * Bridge LaunchWrapper API.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/ITweaker.java">Mojang/LegacyLauncher</a>
 *
 * @since 0.0.1
 */
public interface ITweaker {
    void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile);
    void injectIntoClassLoader(LaunchClassLoader classLoader);
    String getLaunchTarget();
    String[] getLaunchArguments();
}
