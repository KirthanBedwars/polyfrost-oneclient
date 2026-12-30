package net.minecraftforge.fml.common;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableList;
import lombok.Getter;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class Loader {
    private static Loader instance;
    @Getter
    private File configDir;
    private final MinecraftDummyContainer minecraft =
            new MinecraftDummyContainer(FabricLoaderImpl.INSTANCE.getGameProvider().getRawGameVersion());

    public static Loader instance() {
        if (instance == null) {
            instance = new Loader();
        }

        return instance;
    }

    private Loader() {
        File configDir = FabricLoader.getInstance().getConfigDir().toFile();
        try {
            this.configDir = configDir.getCanonicalFile();
        } catch (Exception e) {
            this.configDir = configDir;
        }
    }

    public List<ModContainer> getModList() {
        List<ModContainer> mods = FabricLoader.getInstance().getAllMods()
                .stream()
                .map(ModContainer::interlace$fromFabric)
                .collect(Collectors.toList());

        return ImmutableList.copyOf(mods);
    }

    public static boolean isModLoaded(String modname) {
        return FabricLoader.getInstance().isModLoaded(modname);
    }

    public static void injectData(Object... data) {
        unimplemented();
    }

    public void loadMods() {
        unimplemented();
    }

    public void preinitializeMods() {
        unimplemented();
    }

    public String getCrashInformation() {
        return "Interlace: No crash information available";
    }

    public String getFMLVersionString() {
        return "8.0.99.99+interlace";
    }

    public ModClassLoader getModClassLoader() {
        unimplemented();
        return null;
    }

    public void computeDependencies(String dependencyString, Set<ArtifactVersion> requirements, List<ArtifactVersion> dependencies, List<ArtifactVersion> dependants) {
        unimplemented();
    }

    public Map<String, ModContainer> getIndexedModList() {
        return FabricLoader.getInstance().getAllMods()
                .stream()
                .collect(Collectors.toMap(
                        it -> it.getMetadata().getId(),
                        ModContainer::interlace$fromFabric
                ));
    }

    public void initializeMods() { unimplemented(); }
    public ICrashCallable getCallableCrashInformation() { unimplemented(); return null; }

    public List<ModContainer> getActiveModList() { return getModList(); }

    public LoaderState.ModState getModState(ModContainer mod) { return LoaderState.ModState.LOADED; }

    public String getMCVersionString() {
        return "Minecraft " + FabricLoaderImpl.INSTANCE.getGameProvider().getRawGameVersion();
    }

    public boolean serverStarting(Object server) { unimplemented(); return false; }
    public void serverStarted() { unimplemented(); }
    public void serverStopping() { unimplemented(); }

    public BiMap<ModContainer, Object> getModObjectList() { unimplemented(); return null; }
    public BiMap<Object, ModContainer> getReversedModObjectList() { unimplemented(); return null; }

    public ModContainer activeModContainer() { return getMinecraftModContainer(); }

    public boolean isInState(LoaderState state) { return state == LoaderState.AVAILABLE; }

    public MinecraftDummyContainer getMinecraftModContainer() {
        return this.minecraft;
    }

    public boolean hasReachedState(LoaderState state) { return true; }

    public String getMCPVersionString() {
        return "MCP 9.19"; //TODO: don't hardcode this
    }

    public void serverStopped() { unimplemented(); }
    public boolean serverAboutToStart(Object server) { unimplemented(); return false; }

    public Map<String, String> getFMLBrandingProperties() { unimplemented(); return null; }

    public Map<String, String> getCustomModProperties(String modId) {
        return getIndexedModList().get(modId).getCustomModProperties();
    }

    public List<String> fireMissingMappingEvent(Map<ResourceLocation, Integer> missingBlocks, Map<ResourceLocation, Integer> missingItems, boolean isLocalWorld, Map<ResourceLocation, Integer[]> remapBlocks, Map<ResourceLocation, Integer[]> remapItems) {
        unimplemented();
        return null;
    }

    public void fireRemapEvent(Map<ResourceLocation, Integer[]> remapBlocks, Map<ResourceLocation, Integer[]> remapItems, boolean isFreezing) {
        unimplemented();
    }

    public void runtimeDisableMod(String modId) { unimplemented(); }
    public void loadingComplete() { unimplemented(); }
    public LoaderState getLoaderState() { return LoaderState.AVAILABLE; }
}
