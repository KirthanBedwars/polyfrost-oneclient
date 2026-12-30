

package org.polyfrost.overflowanimations.handler.compatibility

import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.player.Player
import org.polyfrost.oneconfig.api.event.v1.EventManager
import org.polyfrost.overflowparticles.client.config.OverflowParticlesConfig
import org.polyfrost.overflowparticles.client.event.AttackEntityEvent

object OverflowParticlesCompat {
    @JvmStatic
    fun postAttack(player: Player, target: Entity) {
        if (OverflowParticlesConfig.checkInvulnerable) {
            return
        }
        EventManager.INSTANCE.post(AttackEntityEvent(player, target))
    }
}
