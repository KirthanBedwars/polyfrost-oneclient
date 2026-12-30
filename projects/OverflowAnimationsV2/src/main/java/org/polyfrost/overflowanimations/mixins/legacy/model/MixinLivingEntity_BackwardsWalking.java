

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.Mth;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_BackwardsWalking {
    @Shadow
    public float attackAnimationProgress;

    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;bodyMovement(FF)F"), index = 0)
    private float overflowanimations$modernBackwardsWalking(final float bodyYaw) {
        final LivingEntity self = (LivingEntity) (Object) this;
        final double dx = self.x - self.lastX;
        final double dz = self.z - self.lastZ;
        if (!OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().movement.backwardsWalking.isLegacy() || (float) (dx * dx + dz * dz) <= 0.0025000002F || this.attackAnimationProgress > 0.0F) {
            return bodyYaw;
        }

        final float difference = Math.abs(Mth.wrapDegrees(self.yRot) - bodyYaw);
        return 95.0F < difference && difference < 265.0F ? bodyYaw - 180.0F : bodyYaw;
    }
}
