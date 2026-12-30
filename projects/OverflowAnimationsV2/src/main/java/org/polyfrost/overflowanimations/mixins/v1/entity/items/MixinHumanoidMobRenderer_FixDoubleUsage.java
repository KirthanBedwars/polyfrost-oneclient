

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(HumanoidMobRenderer.class)
public abstract class MixinHumanoidMobRenderer_FixDoubleUsage {
    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @WrapOperation(method = "extractHumanoidRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isUsingItem()Z"))
    private static boolean overflowanimations$fixDoubleBlockingVisual(final LivingEntity instance, final Operation<Boolean> original) {
        final boolean value = original.call(instance);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.fixDoubleUsageVisual && instance == Minecraft.getInstance().player) {
            return value && Minecraft.getInstance().options.keyUse.isDown();
        } else {
            return value;
        }
    }
}
