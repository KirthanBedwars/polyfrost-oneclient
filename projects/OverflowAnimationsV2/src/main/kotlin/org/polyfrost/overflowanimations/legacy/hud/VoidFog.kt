

package org.polyfrost.overflowanimations.legacy.hud

import net.minecraft.world.gen.WorldGeneratorType
import net.minecraft.world.level.Level

object VoidFog {
    @JvmStatic
    fun hasVoidFog(world: Level): Boolean = world.data.generatorType !== WorldGeneratorType.FLAT && !world.dimension.hasNoSky()
}
