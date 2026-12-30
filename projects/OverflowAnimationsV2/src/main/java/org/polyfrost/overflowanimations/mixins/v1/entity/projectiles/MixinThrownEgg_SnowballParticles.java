

package org.polyfrost.overflowanimations.mixins.v1.entity.projectiles;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ThrownEgg.class)
public abstract class MixinThrownEgg_SnowballParticles {
    // TODO/NOTE: Should x/y/z speed be 0.0?
    @WrapOperation(method = "handleEntityEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/throwableitemprojectile/ThrownEgg;getItem()Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack overflowanimations$eggSnowballParticles(final ThrownEgg instance, final Operation<ItemStack> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.eggSnowballParticles) {
            return new ItemStack(Items.SNOWBALL);
        } else {
            return original.call(instance);
        }
    }
}
