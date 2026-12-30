package org.polyfrost.interlace.runtime;

import net.minecraft.launchwrapper.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.atomic.AtomicBoolean;

public enum InterlacedRuntime {
    INSTANCE;

    private final Logger logger = LogManager.getLogger(InterlacedRuntime.class);
    private final TransformerAPI transformerApi = new TransformerAPI();
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    public void initialize() {
        if (initialized.getAndSet(true)) {
            return;
        }

        logger.info("Initializing interlace-runtime...");
        Launch.interlace$init();
    }
}
