

package org.polyfrost.overflowanimations.renderer.impl

//? if <26.3 {
/*import com.mojang.blaze3d.systems.RenderPass
*///?} else {
import com.mojang.renderpearl.api.commands.RenderPass
//?}
import org.polyfrost.overflowanimations.renderer.DynamicTransforms
import org.polyfrost.overflowanimations.renderer.buffer.Geometry

class WrappedRenderer(private val pass: RenderPass) : AbstractRenderer() {
    companion object {
        @JvmStatic
        fun of(pass: RenderPass) = WrappedRenderer(pass)
    }

    override fun draw(geometry: Geometry) {
        val dynamicTransforms = this.uniforms[DynamicTransforms.KEY] ?: DynamicTransforms.current()
        this.render(this.pass, geometry, dynamicTransforms)
        if (!geometry.persistent()) {
            geometry.close()
        }
    }
}
