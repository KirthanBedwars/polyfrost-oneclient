

package org.polyfrost.overflowanimations.config.category

import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
import org.polyfrost.overflowanimations.util.enums.UseEquipAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ViewBobbingTiltSetting

class FixesConfigCategory : Category {
    @JvmField
    var fixSneakingFeetPosition = true

    @JvmField
    var fixMirrorArmSwing = true

    @JvmField
    var fixOffHandUsingPose = true

    @JvmField
    var fixCastLineCheck = true

    @JvmField
    var fixCastLineSwing = true

    @JvmField
    var fixFireballClientsideVisual = true

    @JvmField
    var fixTextStrikethroughStyle = true

    @JvmField
    var fixHighAttackSpeedIndicator = true

    @JvmField
    var viewBobbingTilt = if (LEGACY) ViewBobbingTiltSetting.V1_14 else ViewBobbingTiltSetting.VANILLA

    @JvmField
    var upMinPixelTransparencyLimit = true

    @JvmField
    var useEquipAnimation = UseEquipAnimationSetting.V1_8

    @JvmField
    var fixItemUsageVisualInGUI = true

    @JvmField
    var fixDoubleUsageVisual = true

    @JvmField
    var fixArmorSwapEmptyHand = true

    @JvmField
    var oldSkyRenderingCheck = true

    //? if >=26.1 {
    @JvmField
    var smoothParticles = true
    //?}

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "fixes")

        bundle.booleanEntry("fixSneakingFeetPosition")
        bundle.booleanEntry("fixMirrorArmSwing")
        bundle.booleanEntry("fixOffHandUsingPose")
        bundle.booleanEntry("fixCastLineCheck")
        bundle.booleanEntry("fixCastLineSwing")
        bundle.booleanEntry("fixFireballClientsideVisual")
        bundle.booleanEntry("fixTextStrikethroughStyle")
        bundle.booleanEntry("fixHighAttackSpeedIndicator")
        bundle.enumEntry("viewBobbingTilt", ViewBobbingTiltSetting::class.java)
        bundle.booleanEntry("upMinPixelTransparencyLimit")
        bundle.enumEntry("useEquipAnimation", UseEquipAnimationSetting::class.java)
        bundle.booleanEntry("fixItemUsageVisualInGUI")
        bundle.booleanEntry("fixDoubleUsageVisual")
        bundle.booleanEntry("fixArmorSwapEmptyHand")
        bundle.booleanEntry("oldSkyRenderingCheck")
        //? if >=26.1 {
        bundle.booleanEntry("smoothParticles")
        //?}

        return bundle
    }
}
