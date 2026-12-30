

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.SneakBobbingSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class MixinEntity_SneakBobbing {
    @Inject(method = "move", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;makesSteps()Z"))
    private void overflowanimations$modernSneakBobbing(final double dx, final double dy, final double dz, final CallbackInfo ci, @Local(ordinal = 3) final double startX, @Local(ordinal = 5) final double startZ, @Local(ordinal = 0) final boolean sneakingOnGround) {
        final Entity self = (Entity) (Object) this;
        if (OverflowAnimations.isEnabled() && sneakingOnGround && self instanceof LocalPlayer && OverflowAnimationsConfig.instance().movement.sneakBobbing == SneakBobbingSetting.V1_21_2) {
            final double movedX = self.x - startX;
            final double movedZ = self.z - startZ;
            self.walkDistance = (float) (self.walkDistance + Mth.sqrt(movedX * movedX + movedZ * movedZ) * 0.6);
        }
    }
}
