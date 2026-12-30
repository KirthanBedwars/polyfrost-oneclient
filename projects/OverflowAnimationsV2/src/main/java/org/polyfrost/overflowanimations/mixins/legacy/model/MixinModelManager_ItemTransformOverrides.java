

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.render.model.block.BakedModel;
import net.minecraft.client.resource.manager.ResourceManager;
import net.minecraft.client.resource.model.ModelIdentifier;
import net.minecraft.client.resource.model.ModelManager;
import net.minecraft.util.registry.MappedRegistry;
import net.minecraft.util.registry.Registry;
import org.polyfrost.overflowanimations.legacy.model.ItemTransformOverrides;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelManager.class)
public abstract class MixinModelManager_ItemTransformOverrides {
    @Shadow
    private Registry<ModelIdentifier, BakedModel> registry;

    @Inject(method = "reload", at = @At("TAIL"))
    private void overflowanimations$loadVanillaTransforms(final ResourceManager resourceManager, final CallbackInfo ci) {
        ItemTransformOverrides.load((MappedRegistry<ModelIdentifier, BakedModel>) this.registry, Minecraft.getInstance().getResourcePacks().defaultPack);
    }
}
