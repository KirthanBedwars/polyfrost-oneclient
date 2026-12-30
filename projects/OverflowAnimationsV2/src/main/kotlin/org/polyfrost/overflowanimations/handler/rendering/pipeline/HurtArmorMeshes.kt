

package org.polyfrost.overflowanimations.handler.rendering.pipeline

//? if 26.1 {
/*import com.mojang.blaze3d.vertex.ByteBufferBuilder
import com.mojang.blaze3d.vertex.MeshData
import net.minecraft.client.renderer.rendertype.RenderType
import org.lwjgl.system.MemoryUtil

/^*
 * Copies of the hurt armor meshes drawn in the solid pass. Trims are drawn after them and reuse their GPU buffer, and the tint has to go over both.
 ^/
object HurtArmorMeshes {
    private val buffer = ByteBufferBuilder(RenderType.SMALL_BUFFER_SIZE)
    private val meshes = ArrayList<MeshData>()

    @JvmStatic
    fun add(mesh: MeshData) {
        val vertices = mesh.vertexBuffer()
        val size = vertices.remaining()
        MemoryUtil.memCopy(vertices, MemoryUtil.memByteBuffer(buffer.reserve(size), size))
        meshes += MeshData(checkNotNull(buffer.build()), mesh.drawState())
    }

    @JvmStatic
    fun drawOverlays() {
        meshes.forEach(OverflowAnimationsRenderTypes.SHARED_ARMOR_HURT_OVERLAY::draw)
        meshes.clear()
    }
}
*///?}
