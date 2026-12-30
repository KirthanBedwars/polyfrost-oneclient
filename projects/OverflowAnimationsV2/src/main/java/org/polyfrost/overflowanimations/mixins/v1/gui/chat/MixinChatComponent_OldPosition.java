

package org.polyfrost.overflowanimations.mixins.v1.gui.chat;

import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ChatComponent.class)
public abstract class MixinChatComponent_OldPosition {
    @Unique
    private static final int overflowanimations$oldChatY = 28;

    @Expression("40")
    //? if <26.1 {
    /*@ModifyExpressionValue(method = "render(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", at = @At("MIXINEXTRAS:EXPRESSION"))
    *///?} else {
    @ModifyExpressionValue(method = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V", at = @At("MIXINEXTRAS:EXPRESSION"))
    //?}
    private int overflowanimations$oldChatPosition$render(final int original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldChatPosition) {
            return overflowanimations$oldChatY;
        } else {
            return original;
        }
    }

    // TODO
    /*@Expression("40.0")
    @ModifyExpressionValue(method = "handleChatQueueClicked", at = @At("MIXINEXTRAS:EXPRESSION"))
    private double overflowanimations$oldChatPosition$handleChatQueueClicked(double original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldChatPosition) {
            return overflowanimations$oldChatY;
        } else {
            return original;
        }
    }

    @Expression("40.0")
    @ModifyExpressionValue(method = "screenToChatY", at = @At("MIXINEXTRAS:EXPRESSION"))
    private double overflowanimations$oldChatPosition$screenToChatY(double original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldChatPosition) {
            return overflowanimations$oldChatY;
        } else {
            return original;
        }
    }*/
}
