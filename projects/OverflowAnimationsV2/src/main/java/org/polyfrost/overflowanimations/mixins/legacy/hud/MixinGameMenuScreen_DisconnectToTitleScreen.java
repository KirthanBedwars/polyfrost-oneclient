

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.PauseScreen;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PauseScreen.class)
public abstract class MixinGameMenuScreen_DisconnectToTitleScreen {
    @WrapOperation(method = "buttonClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;isIntegratedServerRunning()Z"))
    private boolean overflowanimations$disconnectServerToTitleScreen(final Minecraft instance, final Operation<Boolean> original) {
        return (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.disconnectServerToTitleScreen) || original.call(instance);
    }
}
