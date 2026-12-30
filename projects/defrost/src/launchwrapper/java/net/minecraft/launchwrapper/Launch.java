

package net.minecraft.launchwrapper;

import org.polyfrost.defrost.kickstart.Kickstart;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Bridge LaunchWrapper API.
 * <p>
 * This class contains static fields that are used to store information about the game's environment.
 * <p>
 * They are initialized by Defrost's initialization code before calling any external code.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/Launch.java">Mojang/LegacyLauncher</a>
 * @since 0.0.1
 */
public class Launch {
    public static LaunchClassLoader classLoader = null;
    public static Map<String, Object> blackboard = new HashMap<>();
    public static File minecraftHome = new File(".");
    public static File assetsDir = new File(minecraftHome, "assets");

    public static void main(String[] args) {
        Kickstart.main(args);
    }
}
