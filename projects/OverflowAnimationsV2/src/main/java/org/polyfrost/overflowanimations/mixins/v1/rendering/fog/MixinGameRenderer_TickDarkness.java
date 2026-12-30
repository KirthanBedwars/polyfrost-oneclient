

package org.polyfrost.overflowanimations.mixins.v1.rendering.fog;

import net.minecraft.client.Camera;
//? if <26.1 {
/*import net.minecraft.client.Minecraft;
*///?}
import net.minecraft.client.renderer.GameRenderer;
//? if >=26.1 {
import net.minecraft.client.renderer.state.GameRenderState;
//?}
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.handler.rendering.LegacyFogDarkness;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_TickDarkness {
    @Shadow
    @Final
    private Camera mainCamera;

    @Shadow
    @Final
    //? if <26.1 {
    /*private Minecraft minecraft;
    *///?} else {
    private GameRenderState gameRenderState;
    //?}

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;tick()V", shift = At.Shift.AFTER))
    private void overflowanimations$tickFogDarkness(final CallbackInfo ci) {
        final Entity entity = this.mainCamera.entity();
        if (entity != null) {
            //? if <26.1 {
            /*LegacyFogDarkness.tick(entity, this.minecraft.options.renderDistance().get());
            *///?} else {
            LegacyFogDarkness.tick(entity, this.gameRenderState.optionsRenderState.renderDistance);
            //?}
        }
    }
}
