

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.ArmorShaderOverride;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_ArmorShaderOverride {
    @Shadow
    @Final
    private ReloadableResourceManager resourceManager;

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/packs/resources/ReloadableResourceManager;registerReloadListener(Lnet/minecraft/server/packs/resources/PreparableReloadListener;)V", ordinal = 0, shift = At.Shift.AFTER))
    private void overflowanimations$trackArmorShaderOverride(final GameConfig gameConfig, final CallbackInfo ci) {
        this.resourceManager.registerReloadListener(ArmorShaderOverride.INSTANCE);
    }
}
