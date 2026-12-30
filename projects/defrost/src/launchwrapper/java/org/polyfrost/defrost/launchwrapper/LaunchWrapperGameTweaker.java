

package org.polyfrost.defrost.launchwrapper;

import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;
import org.polyfrost.defrost.api.v0.tweak.transform.GameTransformer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * @since 0.0.1
 */
class LaunchWrapperGameTweaker implements GameTweak {
    private final String version;
    private final List<String> tweakClasses;
    private final List<ITweaker> tweakerList;
    private ITweaker primaryTweaker;

    public LaunchWrapperGameTweaker(String version, List<String> tweakClasses) {
        this.version = version;
        this.tweakClasses = tweakClasses;
        this.tweakerList = new ArrayList<>();

        Launch.blackboard.put("ArgumentList", new ArrayList<>());
        Launch.blackboard.put("TweakClasses", tweakClasses);
        Launch.blackboard.put("Tweaks", tweakerList);
    }

    @Override
    public void initialize(GameLauncher launcher) {
        Launch.minecraftHome = launcher.launchDirectory().toFile();
    }

    @Override
    public Set<GameTransformer<?>> transformers() {
        return Collections.emptySet();
    }
}
