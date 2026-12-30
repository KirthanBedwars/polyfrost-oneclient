package org.polyfrost.defrost.api.v0;

import org.polyfrost.defrost.api.v0.tweak.GameLauncher;

import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;

/**
 * API Package marker.
 *
 * @author xtrm
 * @since 0.0.1
 */
public interface Defrost {
    static Defrost instance() {
        return InstanceProvider.get();
    }

    Map<String, Object> blackboard();

    GameLauncher launcher();
}

/**
 * @author xtrm
 * @since 0.0.1
 */
class InstanceProvider {
    private static final ServiceLoader<Defrost> SERVICE_LOADER =
            ServiceLoader.load(Defrost.class);

    private static Defrost instance;

    private static Defrost findInstance() {
        Iterator<Defrost> iter = SERVICE_LOADER.iterator();
        if (iter.hasNext()) {
            return iter.next();
        }
        throw new IllegalStateException("No Defrost implementation found");
    }

    static Defrost get() {
        if (instance == null) {
            instance = findInstance();
        }
        return instance;
    }
}
