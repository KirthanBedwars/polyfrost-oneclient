

package org.polyfrost.overflowanimations.mixins.v1.entity.cape.movement;

import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting;

@Mixin(AbstractClientPlayer.class)
public abstract class MixinAbstractClientPlayer_CapeTickOrder {
    @Shadow
    @Final
    private ClientAvatarState clientAvatarState;

    @Unique
    private double overflowanimations$tickStartX;

    @Unique
    private double overflowanimations$tickStartY;

    @Unique
    private double overflowanimations$tickStartZ;

    @Inject(method = "tick", at = @At("HEAD"))
    private void overflowanimations$storeTickStartPosition(final CallbackInfo ci) {
        final AbstractClientPlayer self = (AbstractClientPlayer) (Object) this;
        this.overflowanimations$tickStartX = self.getX();
        this.overflowanimations$tickStartY = self.getY();
        this.overflowanimations$tickStartZ = self.getZ();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void overflowanimations$moveCloakAfterMovement(final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().movement.capeMovement != CapeMovementSetting.V1_12) {
            return;
        }

        final AbstractClientPlayer self = (AbstractClientPlayer) (Object) this;
        final double x = self.getX() - this.overflowanimations$tickStartX;
        final double y = self.getY() - this.overflowanimations$tickStartY;
        final double z = self.getZ() - this.overflowanimations$tickStartZ;
        if (x > 10.0 || x < -10.0 || y > 10.0 || y < -10.0 || z > 10.0 || z < -10.0) {
            return;
        }

        this.clientAvatarState.xCloak += x * 0.25;
        this.clientAvatarState.yCloak += y * 0.25;
        this.clientAvatarState.zCloak += z * 0.25;
    }
}
