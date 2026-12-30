

package org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap

//? if <26.3 {
/*import com.mojang.blaze3d.textures.GpuTextureView
*///?} else {
import com.mojang.renderpearl.api.textures.GpuTextureView
//?}
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsPipelines
import org.polyfrost.overflowanimations.renderer.buffer.BasicGeometry
import org.polyfrost.overflowanimations.renderer.impl.DeferredRenderer
import org.polyfrost.overflowanimations.renderer.uniform.DynamicUniformStorage
import org.polyfrost.overflowanimations.renderer.uniform.UniformKey
import org.polyfrost.overflowanimations.util.profile

class LegacyLightmapRenderer : AutoCloseable {
    companion object {
        private val SkyDarken = UniformKey.Float("SkyDarken")
        private val SkyDarkness = UniformKey.Float("SkyDarkness")
        private val BlockLightRed = UniformKey.Float("BlockLightRed")
        private val NightVisionScale = UniformKey.Float("NightVisionScale")
        private val Gamma = UniformKey.Float("Gamma")
        private val UseBrightLightmap = UniformKey.Boolean("UseBrightLightmap")

        private val BASE_GEOMETRY = BasicGeometry(0, 3)
    }

    private val lightmapInfoUniform = DynamicUniformStorage.builder("Legacy Lightmap UBO")
        .with(SkyDarken)
        .with(SkyDarkness)
        .with(BlockLightRed)
        .with(NightVisionScale)
        .with(Gamma)
        .with(UseBrightLightmap)
        .build()

    fun render(state: LegacyLightmapState, textureView: GpuTextureView) {
        if (state.needsUpdate) {
            profile("lightmap") {
                DeferredRenderer.of("Legacy Lightmap Update", textureView, null).use { renderer ->
                    renderer.setPipeline(OverflowAnimationsPipelines.LEGACY_LIGHTMAP)
                    renderer.setUniform(
                        "LightmapInfo",
                        this.lightmapInfoUniform
                            .set(SkyDarken, state.skyDarken)
                            .set(SkyDarkness, state.skyDarkness)
                            .set(BlockLightRed, state.blockLightRed)
                            .set(NightVisionScale, state.nightVisionScale)
                            .set(Gamma, state.gamma)
                            .set(UseBrightLightmap, state.useBrightLightmap)
                            .upload()
                    )
                    renderer.draw(BASE_GEOMETRY)
                }
            }
        }
    }

    override fun close() = this.lightmapInfoUniform.close()
}
