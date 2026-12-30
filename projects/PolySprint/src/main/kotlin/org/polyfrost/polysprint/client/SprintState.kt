

@file:JvmName("SprintState")

package org.polyfrost.polysprint.client

import net.hypixel.data.type.GameType
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import org.polyfrost.oneconfig.api.hypixel.v1.HypixelUtils
import kotlin.jvm.optionals.getOrNull

val isToggleSprintEnabled: Boolean
    get() {
        val client = Minecraft.getInstance()
        if (client.options == null) {
            return false
        }

        PolySprintConfig.syncToggleSprintFromVanilla()
        return PolySprintConfig.toggleSprint
    }

val isToggleSneakEnabled: Boolean
    get() {
        val client = Minecraft.getInstance()
        if (client.options == null) {
            return false
        }

        PolySprintConfig.syncToggleSneakFromVanilla()
        return PolySprintConfig.toggleSneak
    }

fun isSprintingToggled(keyBinding: KeyMapping, original: Boolean): Boolean {
    if (isSprintToggleActive()) {
        return true
    }

    // Vanilla sticky toggleSprint stays on so KeyMapping#isDown reports the toggle and not the press
    // Poll the physical key instead
    if (PolySprintConfig.isEnabled && PolySprintConfig.keybindToggleSprint && isToggleSprintEnabled) {
        return !isScreenOpen() && PolySprintClient.isKeyPhysicallyDown(keyBinding)
    }

    return original
}

fun isSprintToggleActive(): Boolean {
    return !isScreenOpen() && PolySprintConfig.isEnabled &&
        isToggleSprintEnabled && PolySprintConfig.sprintToggled
}

fun isSneakToggleActive(): Boolean {
    return !isScreenOpen() && PolySprintConfig.isEnabled &&
        isToggleSneakEnabled && PolySprintConfig.toggleSneakState
}

// Vanilla releases the sprint and sneak toggles while a screen is open and restores them once it closes,
// but Mixin_StickyKeyBindingSetter cancels that restore because PolySprint owns those key states.
// Mods that read the key mappings directly, such as ViaFabricPlus on <=1.21.4 protocols, would otherwise
// keep seeing them released after the screen closes
fun restoreToggleKeyStates() {
    if (!PolySprintConfig.isEnabled) {
        return
    }

    if (isToggleSprintEnabled) {
        PolySprintConfig.resyncSprintKeyState()
    }

    if (isToggleSneakEnabled) {
        PolySprintConfig.resyncSneakKeyState()
    }
}

fun isSneakingToggled(keyBinding: KeyMapping, wrapped: Boolean): Boolean {
    val raw = keyBinding.isDown
    if (wrapped != raw) {
        return wrapped
    }

    val held = if (PolySprintConfig.keybindToggleSneak) {
        !isScreenOpen() && PolySprintClient.isKeyPhysicallyDown(keyBinding)
    } else {
        raw
    }
    if (held) {
        return true
    }

    return isSneakToggleActive()
}

fun isFlyBoostEnabled(): Boolean {
    val client = Minecraft.getInstance()
    if (client.options == null) {
        return false
    }

    return PolySprintConfig.isEnabled &&
        PolySprintConfig.toggleFlyBoost &&
        // Housing has relaxed anticheat; attempting to use fly boost in Build Battle triggers anticheat lagbacks
        (!HypixelUtils.isHypixel() || HypixelUtils.getLocation().gameType.getOrNull() == GameType.HOUSING)
}

fun isFlyBoostUsingSprintKey(): Boolean {
    val player = Minecraft.getInstance().player ?: return false
    return isFlyBoostEnabled() && player.abilities.flying && player.abilities.instabuild
}

fun isFlyBoosting(): Boolean {
    if (!isFlyBoostUsingSprintKey()) return false
    return PolySprintClient.isKeyPhysicallyDown(Minecraft.getInstance().options.keySprint)
}

internal fun isScreenOpen(): Boolean {
    //? if >=26.2 {
    return Minecraft.getInstance().gui.screen() != null
    //?} else {
    /*return Minecraft.getInstance().screen != null
    *///?}
}
