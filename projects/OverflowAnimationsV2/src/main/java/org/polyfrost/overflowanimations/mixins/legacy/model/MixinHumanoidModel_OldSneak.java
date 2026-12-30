

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.model.entity.HumanoidModel;
import net.minecraft.client.render.model.entity.PlayerModel;
import org.polyfrost.overflowanimations.legacy.model.LegacyEyeHeight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({HumanoidModel.class, PlayerModel.class})
public abstract class MixinHumanoidModel_OldSneak {
    @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isSneaking()Z"))
    private boolean overflowanimations$removeSneakTranslation(final boolean original) {
        return original && !LegacyEyeHeight.isOldSneakModel();
    }
}
