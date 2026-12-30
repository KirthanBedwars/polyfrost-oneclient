

package org.polyfrost.overflowanimations.mixins.legacy.compat;

import dev.rdh.argentum.impl.render.entity.instancing.EntityCapture;
import net.minecraft.client.render.entity.layer.AbstractArmorLayer;
import net.minecraft.client.render.model.block.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.overflowanimations.legacy.entity.LegacyItemRendering;
import org.polyfrost.overflowanimations.legacy.tint.LegacyGlint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(value = EntityCapture.class, remap = false)
public abstract class MixinEntityCapture_Argentum {
    @ModifyVariable(method = "recordItem", at = @At("HEAD"), argsOnly = true)
    private BakedModel overflowanimations$flatItems(final BakedModel model) {
        return LegacyItemRendering.flat ? LegacyItemRendering.flatModel(model) : model;
    }

    @Inject(method = "beginLayer", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$modernArmorGlint(final Object layer, final LivingEntity entity, final CallbackInfoReturnable<Boolean> cir) {
        if (layer instanceof AbstractArmorLayer && LegacyGlint.replacesArmorGlint() && overflowanimations$enchantedArmor(entity)) {
            cir.setReturnValue(false);
        }
    }

    @Unique
    private static boolean overflowanimations$enchantedArmor(final LivingEntity entity) {
        for (int slot = 0; slot < 4; slot++) {
            final ItemStack armor = entity.getArmor(slot);
            if (armor != null && armor.hasEnchantmentGlint()) {
                return true;
            }
        }
        return false;
    }
}
