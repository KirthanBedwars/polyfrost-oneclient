

package org.polyfrost.overflowanimations.handler.rendering

// the texture manager loads it on demand from 26.4 onwards
//? if <26.4 {
/*import com.mojang.blaze3d.platform.NativeImage
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.MipmapStrategy
import net.minecraft.client.renderer.texture.ReloadableTexture
import net.minecraft.client.renderer.texture.TextureContents
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection
import net.minecraft.resources.Identifier
import net.minecraft.server.packs.resources.ResourceManager

class LegacyLogoTexture(id: Identifier) : ReloadableTexture(id) {
    override fun loadContents(resourceManager: ResourceManager): TextureContents {
        Minecraft.getInstance().resourceManager.open(this.resourceId()).use { inputStream ->
            // default metadata stands in for the real metadata file for now
            return TextureContents(
                NativeImage.read(inputStream),
                TextureMetadataSection(
                    TextureMetadataSection.DEFAULT_BLUR,
                    TextureMetadataSection.DEFAULT_CLAMP,
                    MipmapStrategy.AUTO,
                    TextureMetadataSection.DEFAULT_ALPHA_CUTOFF_BIAS
                )
            )
        }
    }
}
*///?}
