

package org.polyfrost.overflowanimations.legacy.entity

import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.client.render.model.block.BakedQuad
import net.minecraft.client.render.texture.TextureAtlasSprite
import net.minecraft.client.resource.model.ModelTransformations
import net.minecraft.core.Direction
import java.util.Collections
import java.util.EnumMap
import java.util.WeakHashMap

object FastGrassModel {
    private val CACHE: MutableMap<BakedModel, BakedModel> = Collections.synchronizedMap(WeakHashMap())

    @JvmStatic
    fun of(model: BakedModel): BakedModel = CACHE.computeIfAbsent(model) { Model(it) }

    private class Model(model: BakedModel) : BakedModel {
        private val faceQuads = EnumMap<Direction, List<BakedQuad>>(Direction::class.java)
        private val quads = withoutOverlay(model.quads)
        private val ambientOcclusion = model.useAmbientOcclusion()
        private val gui3d = model.isGui3d
        private val particleIcon = model.particleIcon
        private val transformations = model.transformations

        init {
            for (direction in Direction.entries) {
                this.faceQuads[direction] = withoutOverlay(model.getQuads(direction))
            }
        }

        private fun withoutOverlay(quads: List<BakedQuad>): List<BakedQuad> {
            val filtered = ArrayList<BakedQuad>(quads.size)
            for (quad in quads) {
                if (!quad.hasTint() || quad.face.axis == Direction.Axis.Y) {
                    filtered.add(quad)
                }
            }

            return filtered
        }

        override fun getQuads(face: Direction): List<BakedQuad>? = this.faceQuads[face]

        override fun getQuads(): List<BakedQuad> = this.quads

        override fun useAmbientOcclusion(): Boolean = this.ambientOcclusion

        override fun isGui3d(): Boolean = this.gui3d

        override fun isCustomRenderer(): Boolean = false

        override fun getParticleIcon(): TextureAtlasSprite = this.particleIcon

        override fun getTransformations(): ModelTransformations = this.transformations
    }
}
