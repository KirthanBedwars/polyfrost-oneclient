

package org.polyfrost.overflowanimations.config.category

import net.minecraft.client.Minecraft
import org.polyfrost.overflowanimations.handler.compatibility.HAS_LUNAR_CLIENT
import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
//? if >1.8.9
import org.polyfrost.overflowanimations.handler.rendering.updateOverlayTint
//? if >=1.21.6
import org.polyfrost.overflowanimations.handler.rendering.lighting.LegacyDiffuseLighting
import org.polyfrost.overflowanimations.util.enums.DamageTintHeldItemsSetting
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.polyfrost.overflowanimations.util.enums.VoidFogSetting
import org.polyfrost.overflowanimations.util.enums.HitColorArmorSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonBlockAnimationSetting
import org.polyfrost.overflowanimations.util.enums.BlockMiningProgressSetting

class OtherConfigCategory : Category {
    // Sky
    @JvmField
    var blueVoidSky = LEGACY

    @JvmField
    var planarSkyFog = false

    @JvmField
    var cloudHeight = LEGACY

    @JvmField
    var playerVoidBox = LEGACY

    @JvmField
    var oldCloudRendering = LEGACY

    @JvmField
    var voidFog = if (LEGACY) VoidFogSetting.PARTICLES else VoidFogSetting.OFF

    // Damage Tint
    @JvmField
    var hitColorArmor = HitColorArmorSetting.RED

    @JvmField
    var glintAffectsArmorTint = false

    @JvmField
    var damageTintHeldItems = DamageTintHeldItemsSetting.OFF

    @JvmField
    var damageTintCape = false

    @JvmField
    var damageTintStyle = DamageTintSetting.VANILLA

    // Other
    @JvmField
    var restoreParticleBlending = LEGACY

    @JvmField
    var lockBlockingArmRotation = LEGACY

    @JvmField
    var blockMiningProgress = if (LEGACY) BlockMiningProgressSetting.V1_20 else BlockMiningProgressSetting.VANILLA

    @JvmField
    var projectileAgeCheck = LEGACY

    @JvmField
    var blockOutlineRendering = LEGACY

    @JvmField
    var disableModelWhilstSleeping = LEGACY

    @JvmField
    var flameDimensions = LEGACY

    @JvmField
    var heldItemArmLogic = false

    @JvmField
    var thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_7

    @JvmField
    var disableInventoryEntityScissor = LEGACY

    @JvmField
    var maxGlintProperties = false

    @JvmField
    var flameOffset = LEGACY

    @JvmField
    var persistentBlockOutline = false

    @JvmField
    var fastGrass = false

    @JvmField
    var oldY0Height = false

    @JvmField
    var oldWaterOverlayOpacity = LEGACY

    @JvmField
    var oldWaterColorFog = LEGACY

    @JvmField
    var oldWaterColorEffects = false

    @JvmField
    var disableRandomBlockRotations = false

    @JvmField
    var legacyDiffuseLighting = LEGACY

    @JvmField
    var legacyLightmap = LEGACY

    @JvmField
    var legacyFogDarkness = LEGACY

    @JvmField
    var legacySplashPosition = LEGACY

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "other")

        bundle.tab("position")
            .enumEntry("thirdPersonBlockAnimation", ThirdPersonBlockAnimationSetting::class.java)

        // Lunar Client handles armor tint itself, but item and cape tint still apply there.
        val damageTint = bundle.group("damage_tint")
        if (!HAS_LUNAR_CLIENT) {
            val interaction = bundle.tab("interaction")
            //? if >1.8.9 {
            interaction.enumEntry("damageTintStyle", DamageTintSetting::class.java) { updateOverlayTint(it) }
            //?} else {
            /*interaction.enumEntry("damageTintStyle", DamageTintSetting::class.java)
            *///?}
            interaction.enumEntry("hitColorArmor", HitColorArmorSetting::class.java)
            damageTint.booleanEntry("glintAffectsArmorTint")
        }

        damageTint.enumEntry("damageTintHeldItems", DamageTintHeldItemsSetting::class.java)
            .booleanEntry("damageTintCape")

        bundle.group("other")
            .booleanEntry("lockBlockingArmRotation")
            .enumEntry("blockMiningProgress", BlockMiningProgressSetting::class.java)
            .booleanEntry("persistentBlockOutline")
            .booleanEntry("blockOutlineRendering")
            .booleanEntry("restoreParticleBlending")
            .booleanEntry("projectileAgeCheck")
            .booleanEntry("disableModelWhilstSleeping")
            .booleanEntry("flameDimensions")
            .booleanEntry("heldItemArmLogic")
            .booleanEntry("disableInventoryEntityScissor")
            .booleanEntry("maxGlintProperties")
            .booleanEntry("flameOffset")
            //? if <26.2 {
            /*.booleanEntry("fastGrass") { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else {
            .booleanEntry("fastGrass") { Minecraft.getInstance().levelExtractor.allChanged() }
            //?}
            .booleanEntry("oldY0Height")
            .booleanEntry("oldWaterOverlayOpacity")
            .booleanEntry("oldWaterColorFog")
            //? if <=1.8.9 {
            /*.booleanEntry("oldWaterColorEffects")
            *///?} elif <26.2 {
            /*.booleanEntry("oldWaterColorEffects") { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else {
            .booleanEntry("oldWaterColorEffects") { Minecraft.getInstance().levelExtractor.allChanged() }
            //?}
            //? if <=1.8.9 {
            /*.booleanEntry("disableRandomBlockRotations") { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else
            .booleanEntry("disableRandomBlockRotations")
            //? if <1.21.6 {
            /*.booleanEntry("legacyDiffuseLighting")
            *///?} else {
            .booleanEntry("legacyDiffuseLighting") { LegacyDiffuseLighting.refresh() }
            //?}
            .booleanEntry("legacyLightmap")
            .booleanEntry("legacyFogDarkness")
            .booleanEntry("legacySplashPosition")

        bundle.group("sky")
            .booleanEntry("oldCloudRendering")
            .booleanEntry("cloudHeight")
            .booleanEntry("blueVoidSky")
            .booleanEntry("playerVoidBox")
            .enumEntry("voidFog", VoidFogSetting::class.java)
            .booleanEntry("planarSkyFog")

        return bundle
    }
}
