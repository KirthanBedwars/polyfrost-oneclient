

package org.polyfrost.overflowanimations.util

import net.minecraft.client.Camera
//? if >=1.21.9 <26.1 {
/*import net.minecraft.client.renderer.state.CameraRenderState
*///?} else {
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.state.level.CameraRenderState
//?}
import net.minecraft.util.Mth

fun Camera.getPositionLerped(): Float {
    return Mth.lerp(
        //? if <26.1 {
        /*this.partialTickTime,
        *///?} else {
        this.getCameraEntityPartialTicks(Minecraft.getInstance().deltaTracker),
        //?}
        this.eyeHeightOld,
        this.eyeHeight
    )
}

fun CameraRenderState.getPositionLerped() = Mth.lerp(
    this.`overflowanimations$getPartialTickTime`(),
    this.`overflowanimations$getOldEyeHeight`(),
    this.`overflowanimations$getEyeHeight`()
)
