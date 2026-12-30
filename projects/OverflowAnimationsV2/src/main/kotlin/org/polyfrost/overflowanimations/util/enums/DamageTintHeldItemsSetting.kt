

package org.polyfrost.overflowanimations.util.enums

enum class DamageTintHeldItemsSetting {
    THIRD_PERSON,
    FIRST_PERSON,
    BOTH,
    OFF;

    fun hasFirstPerson() = this == BOTH || this == FIRST_PERSON

    fun hasThirdPerson() = this == BOTH || this == THIRD_PERSON
}
