

package org.polyfrost.overflowanimations.mixins.v1.rendering.items;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.ItemUtilKt;

@Mixin(ItemStack.class)
public abstract class MixinItemStack_LegacyRarities {
    @WrapOperation(method = "getStyledHoverName", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getRarity()Lnet/minecraft/world/item/Rarity;"))
    private Rarity overflowanimations$itemRarities$getFormattedName(final ItemStack instance, final Operation<Rarity> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacyItemRarities) {
            return ItemUtilKt.getLegacyItemRarity((ItemStack) (Object) this);
        } else {
            return original.call(instance);
        }
    }

    @WrapOperation(method = "getDisplayName", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getRarity()Lnet/minecraft/world/item/Rarity;"))
    private Rarity overflowanimations$itemRarities$toHoverableText(final ItemStack instance, final Operation<Rarity> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacyItemRarities) {
            return ItemUtilKt.getLegacyItemRarity((ItemStack) (Object) this);
        } else {
            return original.call(instance);
        }
    }
}
