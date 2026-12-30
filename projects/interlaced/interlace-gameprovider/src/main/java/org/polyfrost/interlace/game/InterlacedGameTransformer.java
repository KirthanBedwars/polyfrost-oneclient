package org.polyfrost.interlace.game;

import net.fabricmc.loader.impl.game.patch.GameTransformer;

/**
 * @author xtrm
 * @since 0.1.0
 */
class InterlacedGameTransformer extends DelegatedGameTransformer {
    public InterlacedGameTransformer(GameTransformer delegate) {
        super(delegate);
    }

    @Override
    public byte[] transform(String className) {
        System.out.println("Transforming " + className);
        return super.transform(className);
    }
}
