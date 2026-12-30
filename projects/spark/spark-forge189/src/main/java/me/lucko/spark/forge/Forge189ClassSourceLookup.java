package me.lucko.spark.forge;

import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Forge189ClassSourceLookup extends ClassSourceLookup.ByCodeSource {
    private final Path modsDirectory;
    private final Map<Path, String> pathToModMap = new HashMap<>();

    public Forge189ClassSourceLookup() {
        this.modsDirectory = new File(Launch.minecraftHome, "mods").toPath().toAbsolutePath().normalize();
        for (ModContainer mod : Loader.instance().getModList()) {
            File source = mod.getSource();
            if (source != null && source.isFile()) {
                this.pathToModMap.putIfAbsent(source.toPath().toAbsolutePath().normalize(), mod.getModId());
            }
        }
    }

    @Override
    public String identify(Path path) {
        String id = this.pathToModMap.get(path);
        if (id != null) {
            return id;
        }

        if (!path.startsWith(this.modsDirectory)) {
            return null;
        }

        return formatFileName(this.modsDirectory.relativize(path).toString());
    }
}
