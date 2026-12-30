

package org.polyfrost.overflowanimations.handler.rendering

import com.mojang.blaze3d.systems.RenderSystem
import com.mojang.blaze3d.vertex.VertexConsumer
//? if >=26.3 {
import com.mojang.renderpearl.api.commands.RenderPass
//?}
import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.util.ARGB
//? if <26.2 {
/*import org.joml.Matrix4f
*///?}
import org.joml.Vector4f
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.handler.compatibility.IrisPipeline
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsPipelines
import org.polyfrost.overflowanimations.renderer.DynamicTransforms
import org.polyfrost.overflowanimations.renderer.buffer.IndexedGeometry
//? if <26.3 {
/*import org.polyfrost.overflowanimations.renderer.impl.DeferredRenderer
*///?} else {
import org.polyfrost.overflowanimations.renderer.impl.WrappedRenderer
//?}
import org.polyfrost.overflowanimations.renderer.vertex.VertexLayouts
//? if >=26.4
import org.polyfrost.overflowanimations.util.getHorizonHeight
import org.polyfrost.overflowanimations.util.profile

object LegacySkyRenderer {
    private var voidBox: IndexedGeometry? = null
    private var voidBoxOffset = 0.0F

    private fun voidBoxGeometry(offset: Float): IndexedGeometry {
        voidBox?.let {
            if (voidBoxOffset == offset) return it
            it.close()
        }
        return compileVoidBox(offset).also {
            voidBox = it
            voidBoxOffset = offset
        }
    }

    private fun compileVoidBox(offset: Float) =
        IndexedGeometry.compilePersistent(VertexLayouts.POSITIONED_COLOR_QUAD, 20) { vertexConsumer ->
            val color = ARGB.opaque(0)
            vertexConsumer.apply {
                // Left
                addVertex(-1.0F, offset, 1.0F).setColor(color)
                addVertex(1.0F, offset, 1.0F).setColor(color)
                addVertex(1.0F, -1.0F, 1.0F).setColor(color)
                addVertex(-1.0F, -1.0F, 1.0F).setColor(color)

                // Right
                addVertex(-1.0F, -1.0F, -1.0F).setColor(color)
                addVertex(1.0F, -1.0F, -1.0F).setColor(color)
                addVertex(1.0F, offset, -1.0F).setColor(color)
                addVertex(-1.0F, offset, -1.0F).setColor(color)

                // Back
                addVertex(1.0F, -1.0F, -1.0F).setColor(color)
                addVertex(1.0F, -1.0F, 1.0F).setColor(color)
                addVertex(1.0F, offset, 1.0F).setColor(color)
                addVertex(1.0F, offset, -1.0F).setColor(color)

                // Front
                addVertex(-1.0F, offset, -1.0F).setColor(color)
                addVertex(-1.0F, offset, 1.0F).setColor(color)
                addVertex(-1.0F, -1.0F, 1.0F).setColor(color)
                addVertex(-1.0F, -1.0F, -1.0F).setColor(color)

                // Bottom
                addVertex(-1.0F, -1.0F, -1.0F).setColor(color)
                addVertex(-1.0F, -1.0F, 1.0F).setColor(color)
                addVertex(1.0F, -1.0F, 1.0F).setColor(color)
                addVertex(1.0F, -1.0F, -1.0F).setColor(color)
            }
        }

    //? if <26.3 {
    /*@JvmField
    val TOP_GEOMETRY = IndexedGeometry.compilePersistent(VertexLayouts.POSITIONED_QUAD, 676) { vertexConsumer ->
        buildSkyHalf(
            vertexConsumer,
            16.0F,
            false
        )
    }
    *///?} else {
    @JvmField
    var TOP_GEOMETRY: IndexedGeometry? = null
    //?}

    //? if <26.3 {
    /*@JvmField
    val BOTTOM_GEOMETRY = IndexedGeometry.compilePersistent(VertexLayouts.POSITIONED_QUAD, 676) { vertexConsumer ->
        buildSkyHalf(
            vertexConsumer,
            -16.0F,
            true
        )
    *///?} else {
    @JvmField
    var BOTTOM_GEOMETRY: IndexedGeometry? = null
    //?}

    //? if >=26.3 {
    @JvmStatic
    fun initialize() {
        TOP_GEOMETRY = IndexedGeometry.compilePersistent(VertexLayouts.POSITIONED_QUAD, 676) { vertexConsumer ->
            buildSkyHalf(
                vertexConsumer,
                16.0F,
                false
            )
        }
    //?}

        //? if >=26.3 {
        BOTTOM_GEOMETRY = IndexedGeometry.compilePersistent(VertexLayouts.POSITIONED_QUAD, 676) { vertexConsumer ->
            buildSkyHalf(
                vertexConsumer,
                -16.0F,
                true
            )
        }
        //?}
    }

    @JvmStatic
    //? if <26.3 {
    /*fun renderBlueVoid(skyColor: Int, depth: Double) {
        val geometry = BOTTOM_GEOMETRY
    *///?} else {
    fun renderBlueVoid(pass: RenderPass, skyColor: Int, depth: Double) {
        val geometry = BOTTOM_GEOMETRY ?: return
    //?}
        profile("blue_void") {
            //? if <26.3 {
            /*DeferredRenderer.of("Lower Sky Disc").use { renderer ->
            *///?}
            //? if <26.2 {
            /*val matrix = Matrix4f(RenderSystem.getModelViewMatrix()).translate(
            *///?} elif >=26.3 {
            WrappedRenderer.of(pass).use { renderer ->
                pass.pushDebugGroup({ "Lower Sky Disc" })
            //?}
                //? if >=26.2 {
                val matrix = RenderSystem.getModelViewMatrixCopy().translate(
                //?}
                    0.0F,
                    -((depth - 16.0).toFloat()),
                    0.0F
                )

                val color = Vector4f(
                    ARGB.redFloat(skyColor) * 0.2F + 0.04F,
                    ARGB.greenFloat(skyColor) * 0.2F + 0.04F,
                    ARGB.blueFloat(skyColor) * 0.6F + 0.1F,
                    1.0F
                )

                renderer.setPipeline(
                    OverflowAnimationsPipelines.getSkyPipeline(OverflowAnimationsConfig.instance().other.planarSkyFog),
                    IrisPipeline.SKY_BASIC
                )

                renderer.setUniform(
                    DynamicTransforms.KEY,
                    DynamicTransforms.builder()
                        .withModelViewMatrix(matrix)
                        .withShaderColor(color)
                        .build()
                )

                renderer.draw(geometry)
                //? if >=26.3 {
                pass.popDebugGroup()
                //?}
            }
        }
    }

    @JvmStatic
    fun getHorizonEyeHeight(level: ClientLevel, tickDelta: Float) =
        //~ if >=26.4 'getLevelData().getHorizonHeight(level)' -> 'getHorizonHeight()'
        checkNotNull(Minecraft.getInstance().player).getEyePosition(tickDelta).y - level.getHorizonHeight()

    // TODO/NOTE: Figure out why its rendering differently than in 18w07a (last snapshot to have it)
    @JvmStatic
    //? if <26.3 {
    /*fun renderVoidBox(depth: Double) {
    *///?} else {
    fun renderVoidBox(pass: RenderPass, depth: Double) {
    //?}
        profile("player_void_box") {
            //? if <26.3 {
            /*DeferredRenderer.of("Player Void Box").use { renderer ->
            *///?} else {
            WrappedRenderer.of(pass).use { renderer ->
                pass.pushDebugGroup({ "Player Void Box" })
            //?}
                renderer.setPipeline(OverflowAnimationsPipelines.VOID_BOX)
                renderer.draw(voidBoxGeometry(-((depth + 65.0).toFloat())))
                //? if >=26.3 {
                pass.popDebugGroup()
                //?}
            }
        }
    }

    private fun buildSkyHalf(vertexConsumer: VertexConsumer, y: Float, bottom: Boolean) {
        val width = 64
        for (k in -384..384 step width) {
            for (l in -384..384 step width) {
                var g = k
                var h = k + width
                if (bottom) {
                    // Swap them
                    val b = g
                    g = h
                    h = b
                }

                vertexConsumer.addVertex(g.toFloat(), y, l.toFloat())
                vertexConsumer.addVertex(h.toFloat(), y, l.toFloat())
                vertexConsumer.addVertex(h.toFloat(), y, (l + width).toFloat())
                vertexConsumer.addVertex(g.toFloat(), y, (l + width).toFloat())
            }
        }
    }

    @JvmStatic
    fun close() {
        voidBox?.close()
        voidBox = null
        //? if <26.3 {
        /*TOP_GEOMETRY.close()
        BOTTOM_GEOMETRY.close()
        *///?} else {
        TOP_GEOMETRY?.close()
        BOTTOM_GEOMETRY?.close()
        //?}
    }
}
