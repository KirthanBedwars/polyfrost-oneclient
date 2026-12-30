

package org.polyfrost.polysprint.client

import org.polyfrost.oneconfig.api.event.v1.events.Event

sealed interface SprintStateEvent : Event {
    data class Start(val type: Type) : SprintStateEvent
    data class End(val type: Type) : SprintStateEvent

    enum class Type {
        SPRINT,
        SNEAK,
        FLY
    }
}
