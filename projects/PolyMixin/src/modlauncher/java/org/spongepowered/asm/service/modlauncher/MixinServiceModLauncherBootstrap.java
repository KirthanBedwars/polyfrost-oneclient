
package org.spongepowered.asm.service.modlauncher;

import org.spongepowered.asm.service.IMixinServiceBootstrap;
import org.spongepowered.asm.service.ServiceInitialisationException;

import cpw.mods.modlauncher.Launcher;

/**
 * Ain't nobody here 'cept us chickens...
 */
public class MixinServiceModLauncherBootstrap implements IMixinServiceBootstrap {

    @Override
    public String getName() {
        return "ModLauncher";
    }

    @Override
    public String getServiceClassName() {
        return "org.spongepowered.asm.service.modlauncher.MixinServiceModLauncher";
    }

    @Override
    public void bootstrap() {
        try {
            Launcher.INSTANCE.hashCode();
        } catch (Throwable th) {
            throw new ServiceInitialisationException(this.getName() + " is not available");
        }
    }

}
