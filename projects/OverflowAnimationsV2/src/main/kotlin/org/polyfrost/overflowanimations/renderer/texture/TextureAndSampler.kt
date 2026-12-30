

package org.polyfrost.overflowanimations.renderer.texture

//? if <26.3 {
/*import com.mojang.blaze3d.textures.GpuSampler
import com.mojang.blaze3d.textures.GpuTextureView
*///?} else {
import com.mojang.renderpearl.api.textures.GpuSampler
import com.mojang.renderpearl.api.textures.GpuTextureView
//?}
import net.minecraft.client.Minecraft
import net.minecraft.resources.Identifier

data class TextureAndSampler(val textureView: GpuTextureView?, val sampler: GpuSampler?) {
    companion object {
        @JvmStatic
        fun get(location: Identifier): TextureAndSampler {
            val texture = Minecraft.getInstance().textureManager.getTexture(location)
            //~ if >=26.4 'getTextureView(), texture.getSampler()' -> 'textureView(), texture.sampler()'
            return TextureAndSampler(texture.textureView(), texture.sampler())
        }
    }
}
