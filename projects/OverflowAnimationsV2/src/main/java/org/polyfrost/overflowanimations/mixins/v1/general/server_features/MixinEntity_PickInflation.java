

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;

@Mixin(Entity.class)
public abstract class MixinEntity_PickInflation {
    @Inject(method = "getPickRadius", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$pickInflation(final CallbackInfoReturnable<Float> cir) {
        if (ServerFeatureManager.isPresent(ServerFeatures.PICK_INFLATION)) {
            cir.setReturnValue(0.1F);
        }
    }
}
