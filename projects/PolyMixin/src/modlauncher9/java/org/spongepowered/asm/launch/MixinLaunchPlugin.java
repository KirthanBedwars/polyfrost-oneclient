
package org.spongepowered.asm.launch;

import cpw.mods.modlauncher.api.NamedPath;

public class MixinLaunchPlugin extends MixinLaunchPluginLegacy {

    // ModLauncher 9+
    @Override
    public void initializeLaunch(ITransformerLoader transformerLoader, NamedPath[] specialPaths) {
        this.initializeLaunch(transformerLoader);
    }

}
