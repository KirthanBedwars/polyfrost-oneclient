

package org.polyfrost.polysprint

import net.fabricmc.api.ClientModInitializer
import org.polyfrost.polysprint.client.PolySprintClient

class PolySprintEntrypoint : ClientModInitializer {
    override fun onInitializeClient() {
        PolySprintClient.initialize()
    }
}
