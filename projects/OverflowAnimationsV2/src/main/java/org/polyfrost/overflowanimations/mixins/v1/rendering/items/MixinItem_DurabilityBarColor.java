

package org.polyfrost.overflowanimations.mixins.v1.rendering.items;

import net.minecraft.util.ARGB;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.ItemUtilKt;

@Mixin(Item.class)
public abstract class MixinItem_DurabilityBarColor {
    @Inject(method = "getBarColor", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$durabilityBarColors(final ItemStack stack, final CallbackInfoReturnable<Integer> cir) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.durabilityBarColors && !((Item) (Object) this instanceof BundleItem)) {
            final int value = ItemUtilKt.getLegacyDurabilityColorValue(stack);
            cir.setReturnValue(ARGB.color(255 - value, value, 0));
        }
    }
}
