

package org.polyfrost.polysprint.mixins;

import net.minecraft.client.Options;
import org.polyfrost.polysprint.client.PolySprintClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
public class Mixin_Options {
    @Inject(method = "save", at = @At("TAIL"))
    private void polySprint$syncToggleOptions(CallbackInfo ci) {
        PolySprintClient.syncTogglesFromVanillaOptions();
    }
}
