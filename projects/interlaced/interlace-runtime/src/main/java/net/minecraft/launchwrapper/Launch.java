package net.minecraft.launchwrapper;

import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.fabricmc.loader.impl.launch.FabricLauncher;
import net.fabricmc.loader.impl.launch.FabricLauncherBase;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;

public class Launch {
    public static LaunchClassLoader classLoader;
    public static File minecraftHome;
    public static File assetsDir;
    public static Map<String, Object> blackboard;

    public static void interlace$init() {
        FabricLoaderImpl loader = FabricLoaderImpl.INSTANCE;
        Path gameDir = loader.getGameDir();

        minecraftHome = gameDir.toFile();
        assetsDir = Optional.ofNullable(
                loader.getGameProvider().getArguments().get("assetsDir")
        ).map(File::new).orElse(gameDir.resolve("assets").toFile());

        FabricLauncher launcher = FabricLauncherBase.getLauncher();
        List<Path> path = launcher.getClassPath();
        URL[] urls = new URL[path.size()];
        for (int i = 0; i < path.size(); i++) {
            try {
                urls[i] = path.get(i).toUri().toURL();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        classLoader = new LaunchClassLoader(urls);

        blackboard = new HashMap<>();
        blackboard.put("ArgumentList", loader.getLaunchArguments(true));
        List<String> tweakClassNames = new ArrayList<>();
        blackboard.put("TweakClasses", tweakClassNames);
        List<ITweaker> tweakers = new ArrayList<>();
        blackboard.put("Tweaks", tweakers);
    }
}
