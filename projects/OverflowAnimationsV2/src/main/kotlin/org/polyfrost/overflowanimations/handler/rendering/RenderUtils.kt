

package org.polyfrost.overflowanimations.handler.rendering

import com.mojang.blaze3d.systems.RenderSystem
//? if >=1.21.6 <26.3 {
/*import com.mojang.blaze3d.textures.GpuTexture
*///?} else {
import com.mojang.renderpearl.api.textures.GpuTexture
//?}
import com.mojang.blaze3d.vertex.VertexConsumer
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
//? if <26.1 {
/*import net.minecraft.client.gui.GuiGraphics
*///?} else {
import net.minecraft.client.gui.GuiGraphicsExtractor
//?}
import net.minecraft.client.renderer.texture.OverlayTexture
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.joml.Matrix3x2f

fun copyTextureToTexture(source: GpuTexture, destination: GpuTexture) =
    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(
        source,
        destination,
        0,
        0, 0,
        0, 0,
        source.getWidth(0), source.getHeight(0)
    )

//? if <26.1 {
/*fun GuiGraphics.fillVerticalLine(
*///?} else {
fun GuiGraphicsExtractor.fillVerticalLine(
//?}
    x: Int, y: Int,
    length: Int,
    color: Int
) = this.fill(x, y, x + 1, y + length, color)

//? if <26.1 {
/*fun GuiGraphics.fillVerticalGradientLine(
*///?} else {
fun GuiGraphicsExtractor.fillVerticalGradientLine(
//?}
    x: Int, y: Int,
    length: Int,
    startColor: Int,
    endColor: Int
) = this.fillGradient(x, y, x + 1, y + length, startColor, endColor)

//? if <26.1 {
/*fun GuiGraphics.fillHorizontalLine(
*///?} else {
fun GuiGraphicsExtractor.fillHorizontalLine(
//?}
    x: Int, y: Int,
    length: Int,
    color: Int
) = this.fill(x, y, x + length, y + 1, color)

//? if <26.1 {
/*fun GuiGraphics.fillRectangle(
*///?} else {
fun GuiGraphicsExtractor.fillRectangle(
//?}
    x: Int, y: Int,
    width: Int, height: Int,
    color: Int
) = this.fill(x, y, x + width, y + height, color)

//? if <26.1 {
/*fun GuiGraphics.fillFrameGradient(
*///?} else {
fun GuiGraphicsExtractor.fillFrameGradient(
//?}
    x: Int,
    y: Int,
    width: Int,
    height: Int,
    startColor: Int,
    endColor: Int
) {
    this.fillVerticalGradientLine(x, y, height - 2, startColor, endColor)
    this.fillVerticalGradientLine(x + width - 1, y, height - 2, startColor, endColor)
    this.fillHorizontalLine(x, y - 1, width, startColor)
    this.fillHorizontalLine(x, y - 1 + height - 1, width, endColor)
}

//? if <26.1 {
/*fun GuiGraphics.drawScaledText(font: Font, text: String, x: Int, y: Int, scale: Float) {
*///?} else {
fun GuiGraphicsExtractor.drawScaledText(font: Font, text: String, x: Int, y: Int, scale: Float) {
//?}
    val stack = this.pose()
    stack.pushMatrix()
    val originX = stack.m20
    val originY = stack.m21
    stack.setTranslation(0.0F, 0.0F)
    stack.scale(scale, scale)
    stack.setTranslation(originX, originY)
    //? if <26.1 {
    /*this.drawCenteredString(font, text, (x / scale).toInt(), (y / scale).toInt(), 0xFFFFFFFF.toInt())
    *///?} else {
    this.centeredText(font, text, (x / scale).toInt(), (y / scale).toInt(), 0xFFFFFFFF.toInt())
    //?}
    stack.popMatrix()
}

/**
 * Please mojang, just make `overlay texture -> overlay color` and be a part of EntityRenderState :pray: :pray: :pray:
 */
fun resetOverlayTexture() {
    val gameRenderer = Minecraft.getInstance().gameRenderer
    gameRenderer.overlayTexture().close()
    gameRenderer.overlayTexture = OverlayTexture()
}

//? if >=26.4 {
// the hurt tint the next OverlayTexture is built with, or null for vanilla's
@JvmField
var overlayTintOverride: Int? = null
//?}

fun setOverlayColor(color: Int) {
    //? if >=26.4 {
    // OverlayTexture closes its texture right after uploading it, so a new one is built with the tint instead
    overlayTintOverride = color
    try {
        resetOverlayTexture()
    } finally {
        overlayTintOverride = null
    }
    //?} else {
    /*val overlayTexture = Minecraft.getInstance().gameRenderer.overlayTexture()
    val dynamicTexture = overlayTexture.texture
    val pixels = dynamicTexture.pixels
    //? if <26.1 {
    /*if (pixels != null) {
        for (y in 0..<16) {
            for (x in 0..<16) {
                if (y < 8) {
                    pixels.setPixel(x, y, color)
                }
    *///?} else {
    for (y in 0..<16) {
        for (x in 0..<16) {
            if (y < 8) {
                pixels.setPixel(x, y, color)
    //?}
            }
        }
    //? if >=26.1 {
    }
    //?}

    //? if <26.1 {
        /*dynamicTexture.upload()
    }
    *///?} else {
    dynamicTexture.upload()
    //?}
    *///?}
}

fun updateOverlayTint(style: DamageTintSetting = OverflowAnimationsConfig.instance().other.damageTintStyle) {
    if (style == DamageTintSetting.VANILLA) {
        resetOverlayTexture()
    } else {
        setOverlayColor(style.getColor(1.0F))
    }
}

fun VertexConsumer.addVertex2D(pose: Matrix3x2f, x: Float, y: Float): VertexConsumer =
    this.addVertexWith2DPose(pose, x, y)
