

package org.polyfrost.overflowanimations.legacy.compat

import net.fabricmc.loader.api.FabricLoader
import net.minecraft.world.entity.LivingEntity
import org.apache.logging.log4j.LogManager
import org.polyfrost.compose.render.PolyColor
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType

// invokeExact needs its exact argument and return types: Kotlin takes the return type from the cast right around the call
object DamageTint {
    private val ENABLED: MethodHandle?
    private val FADE: MethodHandle?
    private val FADE_DEATH: MethodHandle?
    private val FADE_DURATION: MethodHandle?
    private val COLOR_FOR_ENTITY: MethodHandle?

    init {
        var enabled: MethodHandle? = null
        var fade: MethodHandle? = null
        var fadeDeath: MethodHandle? = null
        var fadeDuration: MethodHandle? = null
        var colorForEntity: MethodHandle? = null
        if (FabricLoader.getInstance().isModLoaded("damagetint")) {
            try {
                val lookup = MethodHandles.publicLookup()
                val config = Class.forName("org.polyfrost.damagetint.client.DamageTintConfig")
                val tracker = Class.forName("org.polyfrost.damagetint.client.utils.DamageVariantTracker")
                val variant = Class.forName("org.polyfrost.damagetint.client.utils.DamageVariant")
                val colorFor = lookup.findStatic(config, "colorFor", MethodType.methodType(PolyColor::class.java, variant))
                val variantOf = lookup.findStatic(tracker, "get", MethodType.methodType(variant, LivingEntity::class.java))
                enabled = lookup.findStaticGetter(config, "enabled", Boolean::class.java)
                fade = lookup.findStaticGetter(config, "fade", Boolean::class.java)
                fadeDeath = lookup.findStaticGetter(config, "fadeDeath", Boolean::class.java)
                fadeDuration = lookup.findStaticGetter(config, "fadeDuration", Float::class.java)
                colorForEntity = MethodHandles.filterArguments(colorFor, 0, variantOf)
            } catch (e: ReflectiveOperationException) {
                LogManager.getLogger("OverflowAnimations/DamageTint").warn("DamageTint is loaded but its config could not be read, the 1.7 damage tint will ignore it", e)
            }
        }
        ENABLED = enabled
        FADE = fade
        FADE_DEATH = fadeDeath
        FADE_DURATION = fadeDuration
        COLOR_FOR_ENTITY = colorForEntity
    }

    fun active(): Boolean {
        try {
            return COLOR_FOR_ENTITY != null && ENABLED != null && ENABLED.invokeExact() as Boolean
        } catch (e: Throwable) {
            throw IllegalStateException(e)
        }
    }

    fun argb(entity: LivingEntity): Int {
        check(COLOR_FOR_ENTITY != null && FADE != null && FADE_DEATH != null && FADE_DURATION != null) { "DamageTint is not active" }
        try {
            val argb = (COLOR_FOR_ENTITY.invokeExact(entity) as PolyColor).argb
            var alpha = (argb ushr 24) / 255.0F
            if (FADE.invokeExact() as Boolean) {
                val duration = FADE_DURATION.invokeExact() as Float
                if (entity.deathTime > 0 && FADE_DEATH.invokeExact() as Boolean) {
                    alpha *= Math.clamp(1.0F - entity.deathTime / duration, 0.0F, 1.0F)
                } else if (entity.deathTime == 0) {
                    alpha *= Math.clamp(entity.hurtTime / duration, 0.0F, 1.0F)
                }
            }
            return ((alpha * 255.0F).toInt() shl 24) or (argb and 0xFFFFFF)
        } catch (e: Throwable) {
            throw IllegalStateException(e)
        }
    }
}
