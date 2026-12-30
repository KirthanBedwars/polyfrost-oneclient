

package org.polyfrost.defrost.api.v0.tweak;

import org.polyfrost.defrost.api.v0.tweak.transform.GameTransformer;

import java.util.Set;

/**
 * Defrost's game tweaking API.
 *
 * @since 0.0.1
 */
public interface GameTweak {
    void initialize(GameLauncher launcher);

    Set<GameTransformer<?>> transformers();
}
