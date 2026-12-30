

package org.polyfrost.overflowanimations.util

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.BowItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.PotionItem
import net.minecraft.world.level.block.CarpetBlock
import net.minecraft.world.level.block.SnowLayerBlock
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory

private fun rotate(poseStack: PoseStack, axis: Axis, degrees: Float) {
    //? if <26.3 {
    /*poseStack.mulPose(axis.rotationDegrees(degrees))
    *///?} else {
    poseStack.rotateDegrees(axis, degrees)
    //?}
}

fun applyMirroredRotation(poseStack: PoseStack, direction: Int, x: Float, y: Float, z: Float) {
    rotate(poseStack, Axis.XP, x)
    rotate(poseStack, Axis.YP, direction * y)
    rotate(poseStack, Axis.ZP, direction * z)
}

fun applyHandCustomization(poseStack: PoseStack, direction: Int, items: ItemsConfigCategory) {
    poseStack.translate(direction * 0.56F, -0.52F, -0.72F)
    poseStack.translate(items.itemOffsetX * 0.05F, items.itemOffsetY * 0.05F, items.itemOffsetZ * 0.05F)
    rotate(poseStack, Axis.YP, direction * 45.0F)
    poseStack.scale(items.itemScaleX, items.itemScaleY, items.itemScaleZ)
    rotate(poseStack, Axis.YP, direction * -45.0F)
    poseStack.translate(direction * -0.56F, 0.52F, 0.72F)
}

fun applyLunarItemPosition(poseStack: PoseStack, stack: ItemStack, direction: Int) {
    val item = stack.item
    if (isSwordItem(stack)) {
        poseStack.translate(0.0F, 0.0F, -0.02F)
        rotate(poseStack, Axis.ZP, direction * -1.0F)
    } else if (item is PotionItem) {
        poseStack.translate(direction * -0.0225F, -0.02F, 0.0F)
        rotate(poseStack, Axis.ZP, direction * 1.0F)
    } else if (isFishingRodItem(stack)) {
        poseStack.translate(direction * 0.08F, -0.0275F, -0.33F)
        poseStack.scale(0.95F, 1.0F, 1.0F)
    } else if (item is BowItem) {
        rotate(poseStack, Axis.YP, direction * 0.9F)
    } else if (item is BlockItem && (item.block is CarpetBlock || item.block is SnowLayerBlock)) {
        poseStack.translate(0.0F, -0.25F, 0.0F)
    }
}

fun applyLunarBowPosition(poseStack: PoseStack, direction: Int) {
    rotate(poseStack, Axis.YP, direction * 45.0F)
    poseStack.translate(direction * -0.2F * 0.4F, 0.0F, -0.175F * 0.4F)
    rotate(poseStack, Axis.ZP, direction * -1.0F)
    rotate(poseStack, Axis.YP, direction * -45.0F)
}

fun applyLunarBlockHitPosition(poseStack: PoseStack, direction: Int) {
    poseStack.translate(direction * -0.55F, 0.2F, 0.1F)
    poseStack.scale(0.85F, 0.85F, 0.85F)
    rotate(poseStack, Axis.ZP, direction * -1.0F)
    rotate(poseStack, Axis.XP, 1.0F)
    rotate(poseStack, Axis.YP, direction * 2.0F)
}
