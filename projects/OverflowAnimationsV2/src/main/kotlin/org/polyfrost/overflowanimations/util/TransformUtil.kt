

package org.polyfrost.overflowanimations.util

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import kotlin.math.exp

fun applyLegacyTransform(poseStack: PoseStack, x: Float, y: Float, z: Float, rotationX: Float, rotationY: Float, rotationZ: Float, scale: Float) {
    if (x == 0.0F && y == 0.0F && z == 0.0F && rotationX == 0.0F && rotationY == 0.0F && rotationZ == 0.0F && scale == 0.0F) {
        return
    }
    poseStack.translate(x, y, z)
    //? if <26.3 {
    /*poseStack.mulPose(Axis.XP.rotationDegrees(rotationX))
    poseStack.mulPose(Axis.YP.rotationDegrees(rotationY))
    poseStack.mulPose(Axis.ZP.rotationDegrees(rotationZ))
    *///?} else {
    poseStack.rotate(Axis.XP.rotationDegrees(rotationX))
    poseStack.rotate(Axis.YP.rotationDegrees(rotationY))
    poseStack.rotate(Axis.ZP.rotationDegrees(rotationZ))
    //?}
    val factor = exp(scale)
    poseStack.scale(factor, factor, factor)
}
