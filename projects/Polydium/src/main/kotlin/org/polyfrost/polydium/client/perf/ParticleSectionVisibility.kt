package org.polyfrost.polydium.client.perf

// Ported from another rendering mod.
class ParticleSectionVisibility private constructor() {
    interface Access {
        fun `polydium$sectionVisibleTick`(): Long

        fun `polydium$sectionVisibleTick`(tick: Long)
    }
}
