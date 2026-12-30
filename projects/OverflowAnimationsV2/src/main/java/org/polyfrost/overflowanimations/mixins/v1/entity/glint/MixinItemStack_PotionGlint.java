

package org.polyfrost.overflowanimations.mixins.v1.entity.glint;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionContents;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.PotionGlintSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public abstract class MixinItemStack_PotionGlint {
    @ModifyReturnValue(method = "hasFoil", at = @At("RETURN"))
    private boolean overflowanimations$potionGlint(final boolean original) {
        final PotionGlintSetting setting = OverflowAnimationsConfig.instance().items.potionGlint;
        if (original || !OverflowAnimations.isEnabled() || (setting != PotionGlintSetting.V1_7 && setting != PotionGlintSetting.V1_8)) {
            return original;
        }

        final ItemStack stack = (ItemStack) (Object) this;
        final PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        return stack.getItem() instanceof PotionItem && contents != null && contents.hasEffects();
    }
}
