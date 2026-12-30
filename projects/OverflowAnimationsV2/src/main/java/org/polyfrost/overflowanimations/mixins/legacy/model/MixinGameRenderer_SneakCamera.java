

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import org.polyfrost.overflowanimations.legacy.model.LegacyEyeHeight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_SneakCamera {
    @Shadow
    private Minecraft minecraft;

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/ItemInHandRenderer;tick()V"))
    private void overflowanimations$tickEyeHeight(final CallbackInfo ci) {
        LegacyEyeHeight.tick(this.minecraft.getCameraEntity());
    }

    @ModifyExpressionValue(method = "transformCamera", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getEyeHeight()F"))
    private float overflowanimations$cameraEyeHeight(final float original, final float tickDelta, @Local final Entity entity) {
        return LegacyEyeHeight.get(entity, original, tickDelta);
    }

    @ModifyExpressionValue(method = "renderAxisIndicators", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getEyeHeight()F"))
    private float overflowanimations$axisIndicatorEyeHeight(final float original, final float tickDelta, @Local final Entity entity) {
        return LegacyEyeHeight.get(entity, original, tickDelta);
    }
}
