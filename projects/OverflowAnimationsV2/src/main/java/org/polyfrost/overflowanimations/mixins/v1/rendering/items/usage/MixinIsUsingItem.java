

package org.polyfrost.overflowanimations.mixins.v1.rendering.items.usage;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.IsUsingItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.ItemUtilKt;

@Mixin(IsUsingItem.class)
public abstract class MixinIsUsingItem {
    @ModifyReturnValue(method = "get", at = @At(value = "RETURN"))
    private boolean overflowanimations$getValue(final boolean original, final ItemStack itemStack, final ClientLevel level, final LivingEntity owner, final int seed, final ItemDisplayContext displayContext) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.usingTextureInGUI.isLegacy() && ItemUtilKt.isRangedWeaponItem(itemStack) && displayContext == ItemDisplayContext.GUI) {
            return false;
        } else {
            return original;
        }
    }
}
