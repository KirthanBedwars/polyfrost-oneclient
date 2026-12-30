

package org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap

interface LightmapStateExtension {
    fun `overflowanimations$getState`(): LegacyLightmapState? {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setState`(state: LegacyLightmapState) {
        throw UnsupportedOperationException()
    }
}
