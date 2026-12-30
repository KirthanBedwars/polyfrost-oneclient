

package me.lucko.spark.ornithe.plugin;

import me.lucko.spark.ornithe.smap.SourceDebugCache;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.IMixinTransformer;
import org.spongepowered.asm.mixin.transformer.ext.Extensions;
import org.spongepowered.asm.mixin.transformer.ext.IExtension;
import org.spongepowered.asm.mixin.transformer.ext.ITargetClassContext;

import java.util.List;
import java.util.Set;

public class OrnitheSparkMixinPlugin implements IMixinConfigPlugin, IExtension {

    private static final Logger LOGGER = LogManager.getLogger("spark");

    @Override
    public void onLoad(String mixinPackage) {
        Object activeTransformer = MixinEnvironment.getCurrentEnvironment().getActiveTransformer();
        if (activeTransformer instanceof IMixinTransformer && ((IMixinTransformer) activeTransformer).getExtensions() instanceof Extensions) {
            ((Extensions) ((IMixinTransformer) activeTransformer).getExtensions()).add(this);
        } else {
            LOGGER.error(
                    "Failed to initialize SMAP parser for spark profiler. " +
                    "Mod information for mixin injected methods is now only available with the async-profiler engine."
            );
        }
    }

    @Override
    public void export(MixinEnvironment env, String name, boolean force, ClassNode classNode) {
        SourceDebugCache.put(name, classNode);
    }

    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String targetClassName, String mixinClassName) { return true; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) { }
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) { }
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) { }
    @Override public boolean checkActive(MixinEnvironment environment) { return true; }
    @Override public void preApply(ITargetClassContext context) { }
    @Override public void postApply(ITargetClassContext context) { }

}
