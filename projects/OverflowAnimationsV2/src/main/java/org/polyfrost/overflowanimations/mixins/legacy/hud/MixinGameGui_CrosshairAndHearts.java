

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.render.Window;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.hud.DebugCrosshair;
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Gui.class)
public abstract class MixinGameGui_CrosshairAndHearts {
    @Shadow
    @Final
    private Minecraft minecraft;

    @ModifyVariable(method = "renderStatusBars", at = @At(value = "STORE", ordinal = 0), index = 4)
    private boolean overflowanimations$useOldHealthLogic(boolean value) { // thanks mixces <3
        /* taken straight from 1.7 */
        /* MC-2930 aimed to revert this... MC-73438 wants to bring this back.... there is no winning :/ */
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.healthBarFlashing.isOld()) {
            boolean i3 = minecraft.player.getMaxHealth() / 3 % 2 == 1;
            if (minecraft.player.getMaxHealth() < 10) {
                i3 = false;
            }
            return i3;
        } else return value;
    }

    @ModifyExpressionValue(method = "hasCrosshair", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;debugEnabled:Z"))
    private boolean overflowanimations$debugCrosshairStyle(final boolean debugEnabled) {
        final DebugCrosshairSetting style = OverflowAnimationsConfig.instance().screen.debugCrosshairStyle;
        return debugEnabled && (!OverflowAnimations.isEnabled() || style == DebugCrosshairSetting.V1_8 || style == DebugCrosshairSetting.VANILLA);
    }

    @ModifyReturnValue(method = "hasCrosshair", at = @At("RETURN"))
    private boolean overflowanimations$hideCrosshairInThirdPerson(final boolean original) {
        return original && (!OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().screen.thirdPersonCrosshair.isLegacy() || this.minecraft.options.perspective == 0);
    }

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;hasCrosshair()Z"))
    private boolean overflowanimations$axisCrosshair(final Gui instance, final Operation<Boolean> original, final float tickDelta, @Local final Window window) {
        final boolean hasCrosshair = original.call(instance);
        if (hasCrosshair && OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.debugCrosshairStyle == DebugCrosshairSetting.V1_12 && DebugCrosshair.isDebugCrosshairVisible(this.minecraft) && this.minecraft.options.perspective == 0) {
            DebugCrosshair.render(this.minecraft, window, tickDelta);
            return false;
        }
        return hasCrosshair;
    }
}
