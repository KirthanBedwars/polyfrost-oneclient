

package org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap

import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.renderer.GameRenderer
import net.minecraft.util.profiling.Profiler
import net.minecraft.world.effect.MobEffects
import org.polyfrost.overflowanimations.util.getLegacySkyDarken

class LegacyLightmapExtractor {
    private var needsUpdate: Boolean = false
    private var blockLightRed: Float = 0.0F

    fun tick(blockLightFlicker: Float) {
        this.blockLightRed += blockLightFlicker - this.blockLightRed
        this.needsUpdate = true
    }

    fun extract(minecraft: Minecraft, state: LegacyLightmapState, tickDelta: Float) {
        state.needsUpdate = this.needsUpdate
        if (this.needsUpdate) {
            val level = minecraft.level ?: return
            val player = minecraft.player ?: return

            val profiler = Profiler.get()
            profiler.push("lightmap")
            state.skyDarken = level.getLegacySkyDarken()
            state.blockLightRed = this.blockLightRed
            //? if <26.1 {
            /*state.skyDarkness = minecraft.gameRenderer.getDarkenWorldAmount(tickDelta)
            *///?} elif 26.1 {
            /*state.skyDarkness = minecraft.gameRenderer.getBossOverlayWorldDarkening(tickDelta)
            *///?} else {
            state.skyDarkness = minecraft.gameRenderer.bossOverlayWorldDarkening(tickDelta)
            //?}
            if (player.hasEffect(MobEffects.NIGHT_VISION)) {
                //? if <26.2 {
                /*state.nightVisionScale = GameRenderer.getNightVisionScale(player, tickDelta)
                *///?} else {
                state.nightVisionScale = GameRenderer.nightVisionScale(player, tickDelta)
                //?}
            }

            state.gamma = minecraft.options.gamma().get().toFloat()
            state.useBrightLightmap = level.dimension() == ClientLevel.END
            profiler.pop()

            this.needsUpdate = false
        }
    }
}
