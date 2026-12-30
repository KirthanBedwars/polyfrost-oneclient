package org.polyfrost.interlace.game;

import net.fabricmc.loader.api.metadata.ModEnvironment;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.impl.game.minecraft.MinecraftGameProvider;
import net.fabricmc.loader.impl.game.minecraft.patch.BrandingPatch;
import net.fabricmc.loader.impl.game.minecraft.patch.EntrypointPatch;
import net.fabricmc.loader.impl.game.minecraft.patch.EntrypointPatchFML125;
import net.fabricmc.loader.impl.game.minecraft.patch.TinyFDPatch;
import net.fabricmc.loader.impl.game.patch.GamePatch;
import net.fabricmc.loader.impl.game.patch.GameTransformer;
import net.fabricmc.loader.impl.launch.FabricLauncher;
import net.fabricmc.loader.impl.metadata.BuiltinModMetadata;
import net.fabricmc.loader.impl.metadata.ContactInformationImpl;
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;
import org.polyfrost.interlace.game.metadata.InterlacedModMetadata;
import org.polyfrost.interlace.game.patch.ModDiscoveryPatch;
import org.polyfrost.interlace.game.patch.TransformerAPIPatch;
import org.polyfrost.interlace.runtime.InterlacedRuntime;

import java.lang.reflect.Field;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.function.Function;

/**
 * A wrapper around Fabric's regular {@link MinecraftGameProvider} that allows
 * hooking into the game provider's lifecycle.
 *
 * @author xtrm
 * @since 0.1.0
 */
public class InterlacedGameProvider extends MinecraftGameProvider {
    private static final String ID_GAMEPROVIDER = "interlace-gameprovider";
    private static final String ID_RUNTIME = "interlace-runtime";
    private static final String ID_HOLDER = "interlace-holder";

    private final List<GamePatch> patchSet = Arrays.asList(
            // Interlace patches
            new ModDiscoveryPatch(),
            new TransformerAPIPatch(),

            // Regular fabric-loader patches
            new EntrypointPatch(this),
            new BrandingPatch(),
            new EntrypointPatchFML125(),
            new TinyFDPatch()
    );
    private GameTransformer gameTransformer;

    @Override
    public Collection<BuiltinMod> getBuiltinMods() {
        List<BuiltinMod> mods = new ArrayList<>(super.getBuiltinMods());

        URL jarUrl = InterlacedGameProvider.class.getProtectionDomain().getCodeSource().getLocation();
        if (jarUrl == null) {
            Log.error(LogCategory.GAME_PROVIDER, "Could not determine library path for interlace jarfile");
            return mods;
        }
        URI jarUri;
        try {
            jarUri = jarUrl.toURI();
        } catch (Exception e) {
            Log.error(LogCategory.GAME_PROVIDER, "Could not determine library path for interlace jarfile", e);
            return mods;
        }

        Path interlaceJarPath = Paths.get(jarUri);
        List<Path> interlacePaths = Collections.singletonList(interlaceJarPath);
        Function<BuiltinModMetadata.Builder, BuiltinModMetadata.Builder> metadataFillerFunction =
                builder -> builder.addAuthor(
                                "Polyfrost",
                                Collections.singletonMap("homepage", "https://polyfrost.org")
                        )
                        .addLicense("ARR")
                        .setEnvironment(ModEnvironment.CLIENT)
                        .setContact(new ContactInformationImpl(
                                new HashMap<String, String>() {{
                                    String url = "https://github.com/Polyfrost/interlace";
                                    put("homepage", url);
                                    put("sources", url);
                                }}
                        ));


        // Add interlace-gameprovider
        {
            String version = InterlacedGameProvider.class.getPackage().getImplementationVersion();
            ModMetadata metadata = metadataFillerFunction.apply(
                    new BuiltinModMetadata.Builder(ID_GAMEPROVIDER, version)
            ).setName("Interlace (GameProvider)").build();
            mods.add(new BuiltinMod(interlacePaths, new InterlacedModMetadata(metadata)));
        }

        // Add interlace-runtime
        {
            String version = InterlacedRuntime.class.getPackage().getImplementationVersion();
            ModMetadata metadata = metadataFillerFunction.apply(
                    new BuiltinModMetadata.Builder(ID_RUNTIME, version)
            ).setName("Interlace (Runtime)").build();
            mods.add(new BuiltinMod(interlacePaths, new InterlacedModMetadata(metadata)));
        }

        // Add holder mod metadata
        {
            ModMetadata metadata = metadataFillerFunction.apply(
                    new BuiltinModMetadata.Builder(ID_HOLDER, "1.0.0")
            ).setName("Interlace").build();
            mods.add(new BuiltinMod(interlacePaths, new InterlacedModMetadata(metadata, true)));
        }

        return mods;
    }

    @Override
    public void initialize(FabricLauncher launcher) {
        Log.info(LogCategory.GAME_PROVIDER, "InterlacedGameProvider initializing");

        // Replace the superclass `transformer`'s patchset with our own
        GameTransformer transformer = super.getEntrypointTransformer();
        try {
            Class<? extends GameTransformer> clazz = transformer.getClass();
            Field patchesField = clazz.getDeclaredField("patches");
            patchesField.setAccessible(true);
            patchesField.set(transformer, patchSet);
        } catch (ReflectiveOperationException e) {
            Log.error(LogCategory.GAME_PROVIDER, "Could not replace superclass transformer's patches", e);
        }

        // Hook into fabric's mod validation layer
//        FabricLoaderImpl loader = FabricLoaderImpl.INSTANCE;
//        loader.getModCandidate()

        super.initialize(launcher);

        this.gameTransformer = new InterlacedGameTransformer(super.getEntrypointTransformer());
    }

    @Override
    public GameTransformer getEntrypointTransformer() {
        assert this.gameTransformer != null;
        return this.gameTransformer;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
