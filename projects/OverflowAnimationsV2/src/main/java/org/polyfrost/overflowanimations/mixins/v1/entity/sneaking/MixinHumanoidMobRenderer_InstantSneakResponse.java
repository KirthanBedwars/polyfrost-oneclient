

package org.polyfrost.overflowanimations.mixins.v1.entity.sneaking;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.EntityUtilKt;

@Mixin(HumanoidMobRenderer.class)
public abstract class MixinHumanoidMobRenderer_InstantSneakResponse {
    @WrapOperation(method = "extractHumanoidRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isCrouching()Z"))
    private static boolean overflowanimations$instantSneakResponse(final LivingEntity instance, final Operation<Boolean> original) {
        if (OverflowAnimations.isEnabled()
                && OverflowAnimationsConfig.instance().movement.sneakAnimation.isInstantResponse()
                && !instance.isSwimming()
                && EntityUtilKt.isSelf(instance)) {
            return Minecraft.getInstance().options.keyShift.isDown() || (instance instanceof Player player && !player.canPlayerFitWithinBlocksAndEntitiesWhen(Pose.STANDING));
        } else {
            return original.call(instance);
        }
    }
}
