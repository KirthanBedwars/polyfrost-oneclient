package org.polyfrost.interlace.game;

import lombok.RequiredArgsConstructor;
import lombok.experimental.Delegate;
import net.fabricmc.loader.impl.game.patch.GameTransformer;

/**
 * @author xtrm
 * @since 0.1.0
 */
@RequiredArgsConstructor
public class DelegatedGameTransformer extends GameTransformer {
    @Delegate
    private final GameTransformer delegate;
}
