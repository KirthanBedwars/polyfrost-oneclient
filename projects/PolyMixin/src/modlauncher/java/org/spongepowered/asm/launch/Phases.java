
package org.spongepowered.asm.launch;

import java.util.EnumSet;

import cpw.mods.modlauncher.serviceapi.ILaunchPluginService.Phase;

/**
 * Pre-built enumsets for returns
 */
public final class Phases {
    
    private Phases() {
    }

    public static final EnumSet<Phase> NONE = EnumSet.<Phase>noneOf(Phase.class);
    public static final EnumSet<Phase> BEFORE_ONLY = EnumSet.<Phase>of(Phase.BEFORE);
    public static final EnumSet<Phase> AFTER_ONLY = EnumSet.<Phase>of(Phase.AFTER);

}
