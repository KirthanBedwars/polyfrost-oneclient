

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.handler.rendering.clouds.LegacyCloudRenderer;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_LoadLegacyClouds {
    @Shadow
    @Final
    private ReloadableResourceManager resourceManager;

    @Definition(id = "resourceManager", field = "Lnet/minecraft/client/Minecraft;resourceManager:Lnet/minecraft/server/packs/resources/ReloadableResourceManager;")
    @Definition(id = "registerReloadListener", method = "Lnet/minecraft/server/packs/resources/ReloadableResourceManager;registerReloadListener(Lnet/minecraft/server/packs/resources/PreparableReloadListener;)V")
    @Definition(id = "levelRenderer", field = "Lnet/minecraft/client/Minecraft;levelRenderer:Lnet/minecraft/client/renderer/LevelRenderer;")
    //? if <26.2 {
    /*@Definition(id = "getCloudRenderer", method = "Lnet/minecraft/client/renderer/LevelRenderer;getCloudRenderer()Lnet/minecraft/client/renderer/CloudRenderer;")
    @Expression("this.resourceManager.registerReloadListener(this.levelRenderer.getCloudRenderer())")
    *///?} else {
    @Definition(id = "cloudRenderer", method = "Lnet/minecraft/client/renderer/LevelRenderer;cloudRenderer()Lnet/minecraft/client/renderer/CloudRenderer;")
    @Expression("this.resourceManager.registerReloadListener(this.levelRenderer.cloudRenderer())")
    //?}
    @Inject(method = "<init>", at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER))
    private void overflowanimations$loadLegacyClouds(final GameConfig gameConfig, final CallbackInfo ci) {
        this.resourceManager.registerReloadListener(LegacyCloudRenderer.INSTANCE);
    }
}
