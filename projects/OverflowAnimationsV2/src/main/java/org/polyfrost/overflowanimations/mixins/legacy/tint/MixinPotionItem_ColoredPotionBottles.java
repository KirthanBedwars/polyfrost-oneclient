

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PotionItem.class)
public abstract class MixinPotionItem_ColoredPotionBottles {
    @Shadow
    public abstract int getPotionColor(int metadata);

    @ModifyExpressionValue(method = "getColorTint", at = @At(value = "CONSTANT", args = "intValue=16777215"))
    private int overflowanimations$tintBottle(final int original, final ItemStack stack) {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.coloredPotionBottles ? this.getPotionColor(stack.getMetadata()) : original;
    }
}
