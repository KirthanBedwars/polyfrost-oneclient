

package org.polyfrost.overflowanimations.mixins.v1.gui.debug;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
//? if >=26.4
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
//? if <26.4 {
/*import net.minecraft.resources.Identifier;
*///?} else
import net.minecraft.resources.ResourceKey;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DebugScreenEntryList.class)
public abstract class MixinDebugScreenEntryList_DebugCrosshairStyle {
    @ModifyReturnValue(method = "isCurrentlyEnabled", at = @At("RETURN"))
    //~ if >=26.4 'final Identifier' -> 'final ResourceKey<DebugScreenEntry>'
    private boolean overflowanimations$debugCrosshairStyle(final boolean enabled, final ResourceKey<DebugScreenEntry> location) {
        return enabled && !(location.equals(DebugScreenEntries.THREE_DIMENSIONAL_CROSSHAIR) && OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.debugCrosshairStyle == DebugCrosshairSetting.V1_7);
    }
}
