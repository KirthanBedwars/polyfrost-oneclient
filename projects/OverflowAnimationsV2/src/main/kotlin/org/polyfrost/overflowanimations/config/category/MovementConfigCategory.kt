

package org.polyfrost.overflowanimations.config.category

import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import org.polyfrost.overflowanimations.util.enums.SneakBobbingSetting
import org.polyfrost.overflowanimations.util.enums.BackwardsWalkingSetting
import org.polyfrost.overflowanimations.util.enums.DamageTiltSetting
import org.polyfrost.overflowanimations.util.enums.HeadRotationInterpolationSetting
import org.polyfrost.overflowanimations.util.enums.UnsneakSetting
import org.polyfrost.overflowanimations.util.enums.SlimArmPositionSetting
import org.polyfrost.overflowanimations.util.enums.SneakEyeHeightSetting

class MovementConfigCategory : Category {
    // (Movement) Cape
    @JvmField
    var capeMovement = if (LEGACY) CapeMovementSetting.V1_12 else CapeMovementSetting.V1_13

    @JvmField
    var disableCapeLean = false

    @JvmField
    var disableCapeSwingRotation = LEGACY

    @JvmField
    var capeChestplateTranslation = LEGACY

    @JvmField
    var capeSneakPosition = false

    // (Movement) Other
    @JvmField
    var sneakAnimation = if (LEGACY) SneakAnimationSetting.V1_7 else SneakAnimationSetting.VANILLA

    @JvmField
    var longerUnsneak = if (LEGACY) UnsneakSetting.LONG else UnsneakSetting.MATCH_SNEAK_ANIMATION

    @JvmField
    var sneakEyeHeight = SneakEyeHeightSetting.VANILLA

    @JvmField
    var backwardsWalking = BackwardsWalkingSetting.VANILLA

    @JvmField
    var uncapBlockingHeadRotation = LEGACY

    @JvmField
    var headRotationInterpolation = if (LEGACY) HeadRotationInterpolationSetting.V1_13 else HeadRotationInterpolationSetting.VANILLA

    @JvmField
    var sneakBobbing = if (LEGACY) SneakBobbingSetting.V1_21_2 else SneakBobbingSetting.VANILLA

    @JvmField
    var deathLimbs = LEGACY

    @JvmField
    var bowArmMovement = LEGACY

    @JvmField
    var damageTilt = if (LEGACY) DamageTiltSetting.V1_8 else DamageTiltSetting.VANILLA

    @JvmField
    var offsetHurtTiltTime = LEGACY

    @JvmField
    var slimArmPosition = if (LEGACY) SlimArmPositionSetting.V1_15 else SlimArmPositionSetting.VANILLA

    @JvmField
    var disableHurtCamera = false

    @JvmField
    var dinnerboneMode = false

    @JvmField
    var dinnerboneModeEntities = false

    @JvmField
    var wavyArms = false

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "movement")

        bundle.tab("interaction")
            .enumEntry("sneakAnimation", SneakAnimationSetting::class.java)
            .enumEntry("longerUnsneak", UnsneakSetting::class.java)
            .enumEntry("damageTilt", DamageTiltSetting::class.java)

        bundle.group("other")
            .enumEntry("sneakEyeHeight", SneakEyeHeightSetting::class.java)
            .enumEntry("sneakBobbing", SneakBobbingSetting::class.java)
            .enumEntry("backwardsWalking", BackwardsWalkingSetting::class.java)
            .enumEntry("headRotationInterpolation", HeadRotationInterpolationSetting::class.java)
            .booleanEntry("uncapBlockingHeadRotation")
            .booleanEntry("bowArmMovement")
            .enumEntry("slimArmPosition", SlimArmPositionSetting::class.java)
            .booleanEntry("deathLimbs")

        bundle.group("modern")
            .booleanEntry("offsetHurtTiltTime")
            .booleanEntry("disableHurtCamera")

        bundle.group("cape")
            .enumEntry("capeMovement", CapeMovementSetting::class.java)
            .booleanEntry("disableCapeLean")
            .booleanEntry("disableCapeSwingRotation")
            .booleanEntry("capeChestplateTranslation")
            .booleanEntry("capeSneakPosition")

        bundle.group("fun")
            .booleanEntry("dinnerboneMode")
            .booleanEntry("dinnerboneModeEntities")
            .booleanEntry("wavyArms")

        return bundle
    }
}
