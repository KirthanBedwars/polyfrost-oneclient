

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.model.entity.PlayerModel;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory;
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerModel.class)
public abstract class MixinPlayerModel_CapeSneakPosition {
    @ModifyExpressionValue(method = "setupAnimation", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isSneaking()Z"))
    private boolean overflowanimations$capeSneakPosition(final boolean original) {
        final MovementConfigCategory movement = OverflowAnimationsConfig.instance().movement;
        return original && (!OverflowAnimations.isEnabled() || (!movement.capeSneakPosition && movement.capeMovement != CapeMovementSetting.V1_13));
    }
}
