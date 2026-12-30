

package org.polyfrost.overflowanimations.handler.compatibility

enum class IrisPipeline {
    BASIC,
    TEXTURED,
    TERRAIN,
    TERRAIN_SOLID,
    TERRAIN_CUTOUT,
    TRANSLUCENT,
    SKY_BASIC,
    SKY_TEXTURED,
    ARMOR_GLINT,
    ENTITIES,
    ENTITIES_TRANSLUCENT,
    CLOUDS,
    BLOCK,
    BLOCK_TRANSLUCENT,
    HAND,
    HAND_TRANSLUCENT,
    PARTICLES,
    PARTICLES_TRANSLUCENT,
    EMISSIVE_ENTITIES,
    BEACON_BEAM,
    LINES;

    companion object {
        @JvmField
        val VALUES = entries.toTypedArray()
    }

    private var value: Enum<*>? = null

    fun <S : Enum<S>> initialize(clazz: Class<S>) {
        this.value = java.lang.Enum.valueOf(clazz, this.name)
    }

    fun internal() = this.value
}
