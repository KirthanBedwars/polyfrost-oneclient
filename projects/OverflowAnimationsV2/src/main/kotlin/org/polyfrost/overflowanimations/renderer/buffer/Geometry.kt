

package org.polyfrost.overflowanimations.renderer.buffer

//? if <26.3 {
/*import com.mojang.blaze3d.systems.RenderPass
*///?}
import com.mojang.blaze3d.systems.RenderSystem
//? if >=26.3 {
import com.mojang.renderpearl.api.commands.RenderPass
//?}
import org.joml.Matrix3x2f
import org.polyfrost.overflowanimations.renderer.vertex.VertexLayouts
import org.polyfrost.overflowanimations.handler.rendering.addVertex2D

interface Geometry : AutoCloseable {
    companion object {
        @JvmStatic
        fun texturedScreenQuad(pose: Matrix3x2f, width: Int, height: Int): IndexedGeometry =
            IndexedGeometry.compile(VertexLayouts.POSITION_TEX_QUAD, 4) { vertexConsumer ->
                vertexConsumer.apply {
                    addVertex2D(pose, width.toFloat(), height.toFloat()).setUv(0.0F, 1.0F)
                    addVertex2D(pose, width.toFloat(), 0.0F).setUv(1.0F, 1.0F)
                    addVertex2D(pose, 0.0F, 0.0F).setUv(1.0F, 0.0F)
                    addVertex2D(pose, 0.0F, height.toFloat()).setUv(0.0F, 0.0F)
                }
            }
    }

    fun bind(pass: RenderPass, autoStorageIndexBuffer: RenderSystem.AutoStorageIndexBuffer)

    fun draw(pass: RenderPass)

    fun persistent(): Boolean

    fun isClosed(): Boolean

    override fun close()
}
