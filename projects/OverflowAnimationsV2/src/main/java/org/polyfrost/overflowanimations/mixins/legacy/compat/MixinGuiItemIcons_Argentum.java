

package org.polyfrost.overflowanimations.mixins.legacy.compat;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.rdh.argentum.impl.render.gui.hud.item.GuiItemIcons;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.util.enums.ItemGlintSetting;
import org.polyfrost.overflowanimations.util.enums.PotionGlintSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = GuiItemIcons.class, remap = false)
public abstract class MixinGuiItemIcons_Argentum {
    @ModifyReturnValue(method = "canBake", at = @At("RETURN"))
    private static boolean overflowanimations$liquidOnlyGlint(final boolean original, final ItemStack item) {
        final ItemsConfigCategory config = OverflowAnimationsConfig.instance().items;
        return original && !(OverflowAnimations.isEnabled() && config.potionGlint == PotionGlintSetting.V1_7 && config.itemGlint != ItemGlintSetting.V1_7 && item.getItem() instanceof PotionItem && item.hasEnchantmentGlint());
    }
}
