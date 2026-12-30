

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.client.render.entity.PlayerRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.overflowanimations.legacy.model.LegacyEyeHeight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(PlayerRenderer.class)
public abstract class MixinPlayerRenderer_OldSneak {
    @ModifyArg(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;DDDFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;DDDFF)V"), index = 2)
    private double overflowanimations$followEyeHeight(final LivingEntity entity, final double dx, final double dy, final double dz, final float yaw, final float tickDelta) {
        final double oldSneak = LegacyEyeHeight.isLocalSneakV113(entity) ? 0.125 : 0.0;
        return dy - LegacyEyeHeight.modelOffset(entity, tickDelta) - oldSneak;
    }
}
