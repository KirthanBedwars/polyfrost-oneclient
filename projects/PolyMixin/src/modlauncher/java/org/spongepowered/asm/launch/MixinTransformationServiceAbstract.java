
package org.spongepowered.asm.launch;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;

import com.google.common.collect.ImmutableList;

import cpw.mods.modlauncher.api.IEnvironment;
import cpw.mods.modlauncher.api.ITransformationService;
import cpw.mods.modlauncher.api.ITransformer;
import cpw.mods.modlauncher.api.IncompatibleEnvironmentException;
import cpw.mods.modlauncher.serviceapi.ILaunchPluginService;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.OptionSpecBuilder;

/**
 * Service for handling transforms mixin under ModLauncher, now abstract to
 * support both Modlauncher 9 and previous versions of Modlauncher
 */
public abstract class MixinTransformationServiceAbstract implements ITransformationService {
    
    private ArgumentAcceptingOptionSpec<String> mixinsArgument;
    private List<String> commandLineMixins = new ArrayList<String>();
    private MixinLaunchPluginLegacy plugin;
    
    @Override
    public String name() {
        return MixinLaunchPluginLegacy.NAME;
    }
    
    @Override
    public void arguments(BiFunction<String, String, OptionSpecBuilder> argumentBuilder) {
        this.mixinsArgument = argumentBuilder.apply("config", "a mixin config to load")
                .withRequiredArg().ofType(String.class);
    }
    
    @Override
    public void argumentValues(OptionResult option) {
        this.commandLineMixins.addAll(option.values(this.mixinsArgument));
    }

    @Override
    public void onLoad(IEnvironment environment, Set<String> otherServices) throws IncompatibleEnvironmentException {
    }

    @Override
    public void initialize(IEnvironment environment) {
        Optional<ILaunchPluginService> plugin = environment.findLaunchPlugin(MixinLaunchPluginLegacy.NAME);
        if (!plugin.isPresent()) {
            throw new MixinInitialisationError("Mixin Launch Plugin Service could not be located");
        }
        ILaunchPluginService launchPlugin = plugin.get();
        if (!(launchPlugin instanceof MixinLaunchPluginLegacy)) {
            throw new MixinInitialisationError("Mixin Launch Plugin Service is present but not compatible");
        }
        this.plugin = (MixinLaunchPluginLegacy)launchPlugin;
        
        MixinBootstrap.start();
        this.plugin.init(environment, this.commandLineMixins);
    }
    
    /**
     * This is "overridden" from Modlauncher 4-8 since it would normally call
     * <tt>beginScanning</tt> which returned <tt>void</tt>. Since we can't
     * override the old method, and omitting it would lead to an Abstract Method
     * Error in ML 8, we instead override <em>this</em> method to avoid calling
     * the now-removed <tt>beginScanning</tt>.
     * 
     * @param environment Scanning env
     * @return discovered containers
     */
    public List<Map.Entry<String, Path>> runScan(IEnvironment environment) {
        return Collections.emptyList();
    }
    
    @SuppressWarnings("rawtypes")
    @Override
    public List<ITransformer> transformers() {
        return ImmutableList.<ITransformer>of();
    }
    
}
