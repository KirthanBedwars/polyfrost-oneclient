package org.polyfrost.interlace.runtime;

import net.minecraft.launchwrapper.Launch;

public class RuntimeInit {
    private static boolean initialized = false;

    public static void init() {
        if (initialized) {
            throw new IllegalStateException("RuntimeInit has already been initialized!");
        }
        initialized = true;

        Launch.interlace$init();
    }
}
