
package org.spongepowered.asm.launch.platform;

import org.spongepowered.asm.util.Constants.ManifestAttributes;

/**
 * Default platform agent, handles the mixin manifest keys such as
 * <tt>MixinConfigs</tt> and <tt>MixinTokenProviders</tt>.
 */
public class MixinPlatformAgentDefault extends MixinPlatformAgentAbstract {

    @Override
    public void prepare() {
        @SuppressWarnings("deprecation")
        String compatibilityLevel = this.handle.getAttribute(ManifestAttributes.COMPATIBILITY);
        if (compatibilityLevel != null) {
            this.manager.setCompatibilityLevel(compatibilityLevel);
        }
        
        String mixinConfigs = this.handle.getAttribute(ManifestAttributes.MIXINCONFIGS);
        if (mixinConfigs != null) {
            for (String config : mixinConfigs.split(",")) {
                this.manager.addConfig(config.trim());
            }
        }
        
        String tokenProviders = this.handle.getAttribute(ManifestAttributes.TOKENPROVIDERS);
        if (tokenProviders != null) {
            for (String provider : tokenProviders.split(",")) {
                this.manager.addTokenProvider(provider.trim());
            }
        }
        
        String connectorClass = this.handle.getAttribute(ManifestAttributes.MIXINCONNECTOR);
        if (connectorClass != null) {
            this.manager.addConnector(connectorClass.trim());
        }
    }

}
