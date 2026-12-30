

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.Entity;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.model.HeadYawLerp;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPacketListener.class)
public abstract class MixinClientPlayNetworkHandler_SmoothHeadYaw {
    @WrapOperation(method = "handleEntityHeadAngles", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;setHeadYaw(F)V"))
    private void overflowanimations$smoothHeadYaw(final Entity entity, final float headYaw, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().movement.headRotationInterpolation.isLegacy() && entity instanceof HeadYawLerp lerp) {
            lerp.overflowanimations$lerpHeadTo(headYaw, 3);
        } else {
            original.call(entity, headYaw);
        }
    }
}
