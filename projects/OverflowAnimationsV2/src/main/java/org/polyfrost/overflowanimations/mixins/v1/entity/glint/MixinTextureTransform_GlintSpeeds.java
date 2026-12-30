

package org.polyfrost.overflowanimations.mixins.v1.entity.glint;

//? if <26.1 {
/*import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
*///?}
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.rendertype.TextureTransform;
//? if >=26.1 {
import org.objectweb.asm.Opcodes;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.ItemGlintSetting;

@Mixin(TextureTransform.class)
public abstract class MixinTextureTransform_GlintSpeeds {
    //? if <26.1 {
    /*@Definition(id = "Double", type = Double.class)
    @Definition(id = "getInstance", method = "Lnet/minecraft/client/Minecraft;getInstance()Lnet/minecraft/client/Minecraft;")
    @Definition(id = "options", field = "Lnet/minecraft/client/Minecraft;options:Lnet/minecraft/client/Options;")
    @Definition(id = "glintSpeed", method = "Lnet/minecraft/client/Options;glintSpeed()Lnet/minecraft/client/OptionInstance;")
    @Definition(id = "get", method = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;")
    @Expression("(Double) (getInstance().options.glintSpeed()).get()")
    @ModifyExpressionValue(method = "setupGlintTexturing", at = @At("MIXINEXTRAS:EXPRESSION"))
    private static Double overflowanimations$forceMaxGlintSpeed(final Double original) {
    *///?} else {
    @ModifyExpressionValue(method = "setupGlintTexturing", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/state/OptionsRenderState;glintSpeed:D", opcode = Opcodes.GETFIELD))
    private static double overflowanimations$forceMaxGlintSpeed(final double original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.maxGlintProperties) {
            // 100% glint speed
            return 1.0D;
        } else {
            return original;
        }
    }

    @ModifyExpressionValue(method = "setupGlintTexturing", at = @At(value = "CONSTANT", args = "doubleValue=8.0"))
    private static double overflowanimations$glintSpeed(final double original, final float scale) {
        if (overflowanimations$legacyItemGlint() && scale == 8.0F) {
            // Value taken from 1.8
            return 1.0D;
        } else {
            return original;
        }
    }

    @ModifyExpressionValue(method = "setupGlintTexturing", at = @At(value = "CONSTANT", args = "floatValue=110000.0"))
    private static float overflowanimations$glintSpeed$horizontal(final float original, final float scale) {
        if (overflowanimations$legacyItemGlint() && scale == 8.0F) {
            // Value taken from 1.7/1.8
            return 4873.0F;
        } else {
            return original;
        }
    }

    @ModifyExpressionValue(method = "setupGlintTexturing", at = @At(value = "CONSTANT", args = "floatValue=30000.0"))
    private static float overflowanimations$glintSpeed$diagonal(final float original, final float scale) {
        if (overflowanimations$legacyItemGlint() && scale == 8.0F) {
            // Value taken from 1.7/1.8
            return 3000.0F;
        } else {
            return original;
        }
    }

    @Unique
    private static boolean overflowanimations$legacyItemGlint() {
        final ItemGlintSetting setting = OverflowAnimationsConfig.instance().items.itemGlint;
        return OverflowAnimations.isEnabled() && (setting == ItemGlintSetting.V1_7 || setting == ItemGlintSetting.V1_8);
    }
}
