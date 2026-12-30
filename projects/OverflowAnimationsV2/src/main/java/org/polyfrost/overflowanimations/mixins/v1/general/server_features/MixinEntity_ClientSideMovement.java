

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;

@Mixin(Entity.class)
public abstract class MixinEntity_ClientSideMovement {
    @Inject(method = "isLocalInstanceAuthoritative", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$clientSideEntityMovement(final CallbackInfoReturnable<Boolean> cir) {
        if (ServerFeatureManager.isPresent(ServerFeatures.CLIENTSIDE_ENTITIES) && !(((Entity) (Object) this) instanceof Player)) {
            cir.setReturnValue(true);
        }
    }
}
