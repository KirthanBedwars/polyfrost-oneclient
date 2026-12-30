

package org.polyfrost.overflowanimations.mixins.v1.general.server_features;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.entity.FishingHookRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager;
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures;
import org.polyfrost.overflowanimations.util.EntityUtilKt;

@Mixin(FishingHookRenderer.class)
public abstract class MixinFishingHookRenderer_HideFirstPersonBobber {
    //? if <26.3 {
    /*@ModifyReturnValue(method = "shouldRender(Lnet/minecraft/world/entity/projectile/FishingHook;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z", at = @At("RETURN"))
    *///?}
    //? if <26.1 {
    /*private boolean overflowanimations$hideBobberAttachedToSelf(final boolean original, final FishingHook entity) {
    *///?} elif >=26.3 {
    @ModifyReturnValue(method = "shouldRender(Lnet/minecraft/world/entity/projectile/FishingHook;Lnet/minecraft/client/renderer/culling/Frustum;DDDF)Z", at = @At("RETURN"))
    //?}
    //? if >=26.1 {
    private boolean overflowanimations$hideBobberAttachedToSelf(final boolean original, final FishingHook entity) {
    //?}
        if (ServerFeatureManager.isPresent(ServerFeatures.HIDE_FIRST_PERSON_ROD_BOBBER) && entity.getHookedIn() != null && EntityUtilKt.isSelf(entity.getHookedIn())) {
            return false;
        } else {
            return original;
        }
    }
}
