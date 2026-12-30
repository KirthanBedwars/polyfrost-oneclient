

package org.polyfrost.polysprint.mixins;

//? if >= 1.21.10 {
import net.minecraft.client.KeyMapping;
import org.polyfrost.polysprint.client.SprintState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Before 1.21.10 a screen opening leaves the sticky toggles down, so there is nothing to restore
@Mixin(KeyMapping.class)
public class Mixin_RestoreToggleKeyStates {
    @Inject(method = "restoreToggleStatesOnScreenClosed", at = @At("RETURN"))
    private static void polysprint$restoreToggleKeyStates(CallbackInfo ci) {
        SprintState.restoreToggleKeyStates();
    }
}
//?}
