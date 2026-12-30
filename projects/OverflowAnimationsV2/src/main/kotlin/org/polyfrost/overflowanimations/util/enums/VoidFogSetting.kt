

package org.polyfrost.overflowanimations.util.enums

enum class VoidFogSetting {
    BOTH,
    PARTICLES,
    FOG,
    OFF;

    fun hasFog() = this == BOTH || this == FOG

    fun hasParticles() = this == BOTH || this == PARTICLES
}
