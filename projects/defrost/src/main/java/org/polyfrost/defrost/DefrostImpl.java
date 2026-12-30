

package org.polyfrost.defrost;

import lombok.Getter;
import lombok.experimental.Accessors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.polyfrost.defrost.api.v0.Defrost;
import org.polyfrost.defrost.api.v0.compat.CompatProvider;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;
import org.polyfrost.defrost.cascade.CascadeGameTweaker;
import org.polyfrost.defrost.util.StartupLogs;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Defrost - A modern take on a minimalist program launcher.
 *
 * @since 0.0.1
 */
@Accessors(fluent = true)
public final class DefrostImpl implements Defrost {
    public static final DefrostImpl INSTANCE = new DefrostImpl();
    private final Logger logger = LogManager.getLogger(DefrostImpl.class);
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    @Getter private final Map<String, Object> blackboard = new HashMap<>();
    private final Set<CompatProvider> compatProviders = new HashSet<>();
    private final Set<GameTweak> gameTweaks = new HashSet<>();
    @Getter private GameLauncher launcher;

    void initialize(String[] args) {
        StartupLogs.printInitializationLogs(this.logger, this::fetchCompatProviders);
    }

    void doTweakLoop() {
        this.gameTweaks.add(new CascadeGameTweaker());
        for (CompatProvider compatProvider : this.compatProviders) {
            compatProvider.provideTweaker().ifPresent(gameTweaks::add);
        }
        logger.info("Loaded {} game tweaks", this.gameTweaks.size());
    }

    private Set<CompatProvider> fetchCompatProviders() {
        try {
            logger.trace("Loading CompatProviders...");
            ServiceLoader<CompatProvider> loader = ServiceLoader.load(CompatProvider.class);
            for (CompatProvider provider : loader) {
                logger.trace("Found CompatProvider: {}", provider.getClass().getName());
                if (!compatProviders.add(provider)) {
                    logger.warn(
                            "Duplicate CompatProvider found in classpath: {}",
                            provider.getClass().getName()
                    );
                }
            }
            logger.debug("Loaded {} CompatProviders", this.compatProviders.size());
        } catch (ServiceConfigurationError e) {
            logger.fatal("Failed to load CompatProviders", e);
            System.exit(1);
        }
        return this.compatProviders;
    }

    boolean getAndSetInitialized() {
        return this.initialized.getAndSet(true);
    }
}
