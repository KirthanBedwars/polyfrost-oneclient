

package org.polyfrost.overflowanimations.mixins.v1.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.player.PlayerModel;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerModel.class)
public abstract class MixinPlayerModel_SlimArmPosition {
    @ModifyExpressionValue(method = "createMesh", at = @At(value = "CONSTANT", args = "floatValue=2.0F"))
    private static float overflowanimations$legacySlimArmPosition(final float original, final CubeDeformation deformation, final boolean slim) {
        return slim && OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.slimArmPosition.isLegacy() ? 2.5F : original;
    }
}
