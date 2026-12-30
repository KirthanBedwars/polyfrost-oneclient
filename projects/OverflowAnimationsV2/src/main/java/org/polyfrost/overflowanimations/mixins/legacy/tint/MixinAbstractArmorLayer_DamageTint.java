

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.layer.AbstractArmorLayer;
import net.minecraft.client.render.model.Model;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.lint.annotations.AllowInjector;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.category.OtherConfigCategory;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractArmorLayer.class)
public abstract class MixinAbstractArmorLayer_DamageTint {
    // Narrower than the real LivingEntityRenderer<?> so setupOverlayColor accepts the entity; the erased descriptor is identical
    @Shadow
    @Final
    private LivingEntityRenderer<LivingEntity> parent;

    @Shadow
    private boolean hasColor;

    @ModifyReturnValue(method = "colorsWhenDamaged", at = @At("RETURN"))
    private boolean overflowanimations$tintArmor(final boolean original) {
        final OtherConfigCategory config = LegacyDamageTint.config();
        return original || (OverflowAnimations.isEnabled() && config.hitColorArmor.isOld() && !LegacyDamageTint.flatTint());
    }

    @AllowInjector.OriginalCall(reason = "Mods that hide the layer by wrapping this call have to catch the extra pass too")
    @WrapOperation(method = "renderArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/model/Model;render(Lnet/minecraft/world/entity/Entity;FFFFFF)V", ordinal = 1))
    private void overflowanimations$flatTintArmor(final Model model, final Entity entity, final float walkAnimationProgress, final float walkAnimationSpeed, final float bob, final float yaw, final float pitch, final float scale, final Operation<Void> original, final LivingEntity armorEntity, final float handSwing, final float handSwingAmount, final float tickDelta, @Local(ordinal = 0) final ItemStack stack) {
        original.call(model, entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
        final OtherConfigCategory config = LegacyDamageTint.config();
        final boolean tintAfterGlint = config.glintAffectsArmorTint && !this.hasColor && stack.isEnchanted();
        if (config.hitColorArmor.isOld() && !tintAfterGlint && LegacyDamageTint.beginFlatPass(entity, tickDelta)) {
            original.call(model, entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
            LegacyDamageTint.endFlatPass();
        }
    }

    @WrapOperation(method = "renderArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/layer/AbstractArmorLayer;renderEnchantmentGlint(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/render/model/Model;FFFFFFF)V"))
    private void overflowanimations$glintTint(final AbstractArmorLayer<?> instance, final LivingEntity entity, final Model model, final float walkAnimationProgress, final float walkAnimationSpeed, final float tickDelta, final float bob, final float yaw, final float pitch, final float scale, final Operation<Void> original) {
        final OtherConfigCategory config = LegacyDamageTint.config();
        final boolean suspendCombiners = OverflowAnimations.isEnabled() && config.hitColorArmor.isOld() && !config.glintAffectsArmorTint && !LegacyDamageTint.flatTint() && LegacyDamageTint.isHurt(entity);
        if (suspendCombiners) {
            this.parent.tearDownOverlayColor();
        }

        original.call(instance, entity, model, walkAnimationProgress, walkAnimationSpeed, tickDelta, bob, yaw, pitch, scale);
        if (suspendCombiners) {
            this.parent.setupOverlayColor(entity, tickDelta, true);
        }

        if (config.hitColorArmor.isOld() && config.glintAffectsArmorTint && LegacyDamageTint.beginFlatPass(entity, tickDelta)) {
            model.render(entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
            LegacyDamageTint.endFlatPass();
        }
    }
}
