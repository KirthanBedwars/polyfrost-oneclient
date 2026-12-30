

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
//? if >=26.1 {
import net.minecraft.client.Minecraft;
//?}
import net.minecraft.client.renderer.GameRenderer;
//? if >=1.21.9 <26.1 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?}
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {
    @Shadow
    @Final
    private Camera mainCamera;

    //? if >=26.1 {
    @Shadow
    @Final
    private Minecraft minecraft;
    //?}

    @Inject(method = "extractCamera", at = @At("TAIL"))
    //? if >=1.21.9 <26.1 {
    /*private void overflowanimations$setupCameraState(final CallbackInfo ci, @Local(ordinal = 0) final CameraRenderState cameraState) {
        cameraState.overflowanimations$setPartialTickTime(this.mainCamera.getPartialTickTime());
    *///?} else {
    private void overflowanimations$setupCameraState(final CallbackInfo ci, @Local(name = "cameraState") final CameraRenderState cameraState) {
        cameraState.overflowanimations$setPartialTickTime(this.mainCamera.getCameraEntityPartialTicks(this.minecraft.getDeltaTracker()));
    //?}
        cameraState.overflowanimations$setOldEyeHeight(this.mainCamera.eyeHeightOld);
        cameraState.overflowanimations$setEyeHeight(this.mainCamera.eyeHeight);
        cameraState.overflowanimations$setYRot(this.mainCamera.yRot());
        cameraState.overflowanimations$setXRot(this.mainCamera.xRot());
    }
}
