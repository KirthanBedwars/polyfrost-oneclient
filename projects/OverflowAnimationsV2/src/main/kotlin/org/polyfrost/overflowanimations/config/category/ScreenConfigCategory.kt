

package org.polyfrost.overflowanimations.config.category

import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
//? if >1.8.9
import org.polyfrost.overflowanimations.util.reinitializeInventorySlots
import org.polyfrost.overflowanimations.util.enums.InventoryEffectsSetting
import org.polyfrost.overflowanimations.util.enums.TabListSetting
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.CameraVersionSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.HeartFlashingSetting

class ScreenConfigCategory : Category {
    @JvmField
    var cameraVersion = if (LEGACY) CameraVersionSetting.V1_8 else CameraVersionSetting.VANILLA

    @JvmField
    var thirdPersonCrosshair = if (LEGACY) ThirdPersonCrosshairSetting.V1_9 else ThirdPersonCrosshairSetting.VANILLA

    @JvmField
    var healthBarFlashing = if (LEGACY) HeartFlashingSetting.V1_7 else HeartFlashingSetting.V1_8

    @JvmField
    var centerScrollableListWidgets = false

    @JvmField
    var listWidgetSelectedBorderColor = LEGACY

    @JvmField
    var legacyWidgetHoverTextColor = LEGACY

    @JvmField
    var disableDebugHudBackground = false

    @JvmField
    var debugHudTextShadow = false

    @JvmField
    var disableCameraTransparentPassthrough = LEGACY

    @JvmField
    var tooltipStyleRendering = LEGACY

    @JvmField
    var slotHoverStyleRendering = LEGACY

    @JvmField
    var listBackgroundGradient = LEGACY

    @JvmField
    var inventoryEffects = if (LEGACY) InventoryEffectsSetting.V1_8 else InventoryEffectsSetting.VANILLA

    @JvmField
    var panoramaRendering = LEGACY

    @JvmField
    var legacyLoadingScreen = LEGACY

    @JvmField
    var legacyLoadingScreenProgressBar = false

    @JvmField
    var oldChatPosition = LEGACY

    @JvmField
    var oldCrosshairPosition = LEGACY

    @JvmField
    var disconnectServerToTitleScreen = false

    @JvmField
    var oldCraftingSlotsPosition = false

    @JvmField
    var debugCrosshairStyle = DebugCrosshairSetting.VANILLA

    @JvmField
    var tabListStyle = TabListSetting.V1_8

    @JvmField
    var legacyDebugScreen = false

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "screen")

        bundle.tab("interaction")
            .enumEntry("cameraVersion", CameraVersionSetting::class.java)

        bundle.tab("hud")
            .enumEntry("healthBarFlashing", HeartFlashingSetting::class.java)
            .enumEntry("thirdPersonCrosshair", ThirdPersonCrosshairSetting::class.java)
            .enumEntry("inventoryEffects", InventoryEffectsSetting::class.java)
            .enumEntry("tabListStyle", TabListSetting::class.java)
            .enumEntry("debugCrosshairStyle", DebugCrosshairSetting::class.java)

        bundle.booleanEntry("centerScrollableListWidgets")
        bundle.booleanEntry("listWidgetSelectedBorderColor")
        bundle.booleanEntry("legacyWidgetHoverTextColor")
        bundle.booleanEntry("disableDebugHudBackground")
        bundle.booleanEntry("debugHudTextShadow")
        bundle.booleanEntry("disableCameraTransparentPassthrough")
        bundle.booleanEntry("tooltipStyleRendering")
        bundle.booleanEntry("slotHoverStyleRendering")
        bundle.booleanEntry("listBackgroundGradient")
        bundle.booleanEntry("panoramaRendering")
        bundle.booleanEntry("legacyLoadingScreen")
        bundle.booleanEntry("legacyLoadingScreenProgressBar")
        bundle.booleanEntry("oldChatPosition")
        bundle.booleanEntry("oldCrosshairPosition")
        bundle.booleanEntry("disconnectServerToTitleScreen")
        //? if >1.8.9 {
        bundle.booleanEntry("oldCraftingSlotsPosition") { reinitializeInventorySlots() }
        //?} else
        //bundle.booleanEntry("oldCraftingSlotsPosition")

        bundle.group("legacy_hud")
            .booleanEntry("legacyDebugScreen")

        return bundle
    }
}
