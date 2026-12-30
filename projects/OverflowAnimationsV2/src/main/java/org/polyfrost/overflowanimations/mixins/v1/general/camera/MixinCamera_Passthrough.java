

package org.polyfrost.overflowanimations.mixins.v1.general.camera;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Camera;
import net.minecraft.world.level.ClipContext;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(Camera.class)
public abstract class MixinCamera_Passthrough {
    @WrapOperation(method = "getMaxZoom", at = @At(value = "FIELD", target = "Lnet/minecraft/world/level/ClipContext$Block;VISUAL:Lnet/minecraft/world/level/ClipContext$Block;", opcode = Opcodes.GETSTATIC))
    private ClipContext.Block overflowanimations$cameraTransparentPassthrough(final Operation<ClipContext.Block> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.disableCameraTransparentPassthrough) {
            return ClipContext.Block.OUTLINE;
        } else {
            return original.call();
        }
    }
}
