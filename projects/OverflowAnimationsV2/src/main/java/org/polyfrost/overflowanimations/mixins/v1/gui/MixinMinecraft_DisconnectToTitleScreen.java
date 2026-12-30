

package org.polyfrost.overflowanimations.mixins.v1.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_DisconnectToTitleScreen {
    @WrapOperation(method = "disconnectFromWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;isLocalServer()Z"))
    private boolean overflowanimations$disconnectServerToTitleScreen(final Minecraft instance, final Operation<Boolean> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.disconnectServerToTitleScreen) {
            return true;
        } else {
            return original.call(instance);
        }
    }
}
