

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;

@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer_FixSprinting extends AbstractClientPlayer {
    public MixinLocalPlayer_FixSprinting(final ClientLevel clientLevel, final GameProfile gameProfile) {
        super(clientLevel, gameProfile);
    }

    @ModifyReturnValue(method = "isSprintingPossible", at = @At("RETURN"))
    private boolean overflowanimations$fixItemUseSprinting(final boolean original) {
        if ((ServerFeatureManager.isPresent(ServerFeatures.FIX_SPRINT_ITEM_USE) && this.isUsingItem())
                || (ServerFeatureManager.isPresent(ServerFeatures.FIX_SPRINT_SNEAKING) && this.isCrouching())) {
            return false;
        } else {
            return original;
        }
    }
}
