

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityS2CPacket;
import net.minecraft.util.Mth;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class MixinClientPlayNetworkHandler_DirectionalDamageTilt {
    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @Inject(method = "handleEntityVelocity", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;lerpVelocity(DDD)V"))
    private void overflowanimations$directionalDamageTilt(final EntityVelocityS2CPacket packet, final CallbackInfo ci, @Local final Entity entity) {
        if (!OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().movement.damageTilt.isLegacy() || entity != Minecraft.getInstance().player || ((LivingEntity) entity).hurtTime < 9) {
            return;
        }

        final double pushX = packet.getVelocityX() / 8000.0;
        final double pushZ = packet.getVelocityZ() / 8000.0;
        if (pushX * pushX + pushZ * pushZ > 0.2 * 0.2) {
            ((LivingEntity) entity).damagedSwingDir = (float) (Mth.fastAtan2(-pushZ, -pushX) * 180.0 / Math.PI - entity.yRot);
        }
    }
}
