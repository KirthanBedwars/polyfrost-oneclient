

package org.polyfrost.overflowanimations.handler.rendering.panorama

import com.mojang.blaze3d.systems.RenderSystem
//? if <26.3 {
/*import com.mojang.blaze3d.textures.FilterMode
import com.mojang.blaze3d.textures.GpuTextureView
*///?}
import com.mojang.blaze3d.vertex.VertexConsumer
//? if >=26.3 {
import com.mojang.renderpearl.api.textures.FilterMode
import com.mojang.renderpearl.api.textures.GpuTextureView
//?}
//? if >=26.4
import net.minecraft.client.gui.GuiPipeline
import net.minecraft.client.gui.navigation.ScreenRectangle
import net.minecraft.client.gui.render.TextureSetup
//? if <26.1 {
/*import net.minecraft.client.gui.render.state.GuiElementRenderState
*///?}
//? if <26.4
//import net.minecraft.client.renderer.pipeline.RenderPipelines
//? if >=26.1 {
import net.minecraft.client.renderer.state.gui.GuiElementRenderState
//?}
import net.minecraft.util.ARGB
import org.joml.Matrix3x2f
import org.polyfrost.overflowanimations.handler.rendering.addVertex2D

class LegacyPanoramaBlitTexture(
    val pose: Matrix3x2f,
    val textureView: GpuTextureView,
    val width: Int,
    val height: Int
) : GuiElementRenderState {
    override fun buildVertices(vertexConsumer: VertexConsumer) {
        val color = ARGB.white(1.0F)
        val aspect = if (this.width > this.height) 120.0F / this.width else 120.0F / this.height
        val sw = this.width * aspect / 256.0F
        val sh = this.height * aspect / 256.0F
        vertexConsumer
            .addVertex2D(this.pose, 0.0F, this.height.toFloat())
            .setUv(0.5F - sh, 0.5F + sw)
            .setColor(color)
        vertexConsumer
            .addVertex2D(this.pose, this.width.toFloat(), this.height.toFloat())
            .setUv(0.5F - sh, 0.5F - sw)
            .setColor(color)
        vertexConsumer
            .addVertex2D(this.pose, this.width.toFloat(), 0.0F)
            .setUv(0.5F + sh, 0.5F - sw)
            .setColor(color)
        vertexConsumer
            .addVertex2D(this.pose, 0.0F, 0.0F)
            .setUv(0.5F + sh, 0.5F + sw)
            .setColor(color)
    }

    //? if <26.4 {
    /*override fun pipeline() = RenderPipelines.GUI_TEXTURED
    *///?} else
    override fun pipeline() = GuiPipeline.TEXTURED

    override fun textureSetup() =
        TextureSetup.singleTexture(this.textureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR))

    override fun scissorArea() = null

    override fun bounds() = ScreenRectangle(0, 0, this.width, this.height)
}
