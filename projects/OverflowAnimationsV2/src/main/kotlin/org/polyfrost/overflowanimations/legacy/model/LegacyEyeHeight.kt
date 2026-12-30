

package org.polyfrost.overflowanimations.legacy.model

import net.minecraft.client.Minecraft
import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.player.Player
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import java.lang.ref.WeakReference

// entities are compared by identity here, Entity.equals compares network IDs
object LegacyEyeHeight {
    private const val STANDING_EYE_HEIGHT = 1.62F
    private const val OLD_SNEAK_OFFSET = 0.08F

    private var lastEyeHeight = Float.NaN
    private var eyeHeight = 0.0F

    // weak, otherwise it would keep the old world in memory after leaving it
    private var lastCamera = WeakReference<Entity>(null)
    private var lastSleeping = false

    private fun config(): MovementConfigCategory = OverflowAnimationsConfig.instance().movement

    private fun isSmooth(): Boolean {
        val setting = config().sneakAnimation
        return OverflowAnimations.isEnabled() && (setting == SneakAnimationSetting.V1_7 || setting == SneakAnimationSetting.V1_13 || setting == SneakAnimationSetting.V1_14)
    }

    private fun target(entity: Entity): Float {
        if (OverflowAnimations.isEnabled() && !config().sneakEyeHeight.isLegacy && entity is Player && entity.isSneaking && !entity.isSleeping && !entity.abilities.flying) {
            return 1.27F
        }

        return entity.eyeHeight
    }

    @JvmStatic
    fun tick(camera: Entity) {
        val target = target(camera)
        val sleeping = camera is Player && camera.isSleeping
        if (lastEyeHeight.isNaN() || camera !== lastCamera.get() || sleeping != lastSleeping) {
            eyeHeight = target
            lastCamera = WeakReference(camera)
        }
        lastSleeping = sleeping

        lastEyeHeight = eyeHeight
        val sneakAnimation = config().sneakAnimation
        if (isSmooth() && config().longerUnsneak.isOld && target > eyeHeight) {
            eyeHeight += (target - eyeHeight) * 0.6F
        } else if (OverflowAnimations.isEnabled() && (sneakAnimation == SneakAnimationSetting.V1_13 || sneakAnimation == SneakAnimationSetting.V1_14)) {
            eyeHeight += (target - eyeHeight) * 0.5F
        } else {
            eyeHeight = target
        }
    }

    @JvmStatic
    fun get(camera: Entity, vanillaEyeHeight: Float, tickDelta: Float): Float {
        if (isSmooth()) {
            return lastEyeHeight + (eyeHeight - lastEyeHeight) * tickDelta
        }

        return if (!OverflowAnimations.isEnabled() || config().sneakEyeHeight.isLegacy) vanillaEyeHeight else target(camera)
    }

    @JvmStatic
    fun isOldSneakModel(): Boolean = OverflowAnimations.isEnabled() && config().sneakAnimation == SneakAnimationSetting.V1_7

    @JvmStatic
    fun isLocalSneakV113(entity: Entity): Boolean =
        OverflowAnimations.isEnabled() && config().sneakAnimation == SneakAnimationSetting.V1_13 && entity === Minecraft.getInstance().player && entity.isSneaking

    @JvmStatic
    fun modelOffset(entity: Entity, tickDelta: Float): Float {
        val minecraft = Minecraft.getInstance()
        if (!isOldSneakModel() || entity !== minecraft.player || minecraft.cameraEntity !== entity || minecraft.player.isSleeping) {
            return 0.0F
        }

        return Mth.clamp(STANDING_EYE_HEIGHT - get(entity, STANDING_EYE_HEIGHT, tickDelta), 0.0F, OLD_SNEAK_OFFSET)
    }
}
