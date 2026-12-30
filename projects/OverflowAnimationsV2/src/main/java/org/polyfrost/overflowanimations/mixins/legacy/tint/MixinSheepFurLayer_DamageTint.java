

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.client.render.entity.layer.SheepFurLayer;
import net.minecraft.entity.living.mob.passive.animal.SheepEntity;
import net.minecraft.client.render.model.entity.SheepFurModel;
import net.minecraft.world.entity.Entity;
import org.polyfrost.lint.annotations.AllowInjector;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SheepFurLayer.class)
public abstract class MixinSheepFurLayer_DamageTint {
    @ModifyReturnValue(method = "colorsWhenDamaged", at = @At("RETURN"))
    private boolean overflowanimations$skipCombinerTint(final boolean original) {
        return original && !LegacyDamageTint.flatTint();
    }

    @AllowInjector.OriginalCall(reason = "Mods that hide the layer by wrapping this call have to catch the extra pass too")
    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/model/entity/SheepFurModel;render(Lnet/minecraft/world/entity/Entity;FFFFFF)V"))
    private void overflowanimations$flatTint(final SheepFurModel model, final Entity entity, final float walkAnimationProgress, final float walkAnimationSpeed, final float bob, final float yaw, final float pitch, final float scale, final Operation<Void> original, final SheepEntity sheep, final float handSwing, final float handSwingAmount, final float tickDelta) {
        final boolean savesMatrix = LegacyDamageTint.beginBasePass(entity);
        original.call(model, entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
        if (savesMatrix) {
            GlStateManager.popMatrix();
        }

        if (LegacyDamageTint.beginFlatPass(entity, tickDelta)) {
            original.call(model, entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
            LegacyDamageTint.endFlatPass();
        }
    }
}
