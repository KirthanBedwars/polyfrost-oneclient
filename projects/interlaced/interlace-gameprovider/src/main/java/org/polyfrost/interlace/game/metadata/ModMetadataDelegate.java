package org.polyfrost.interlace.game.metadata;

import lombok.RequiredArgsConstructor;
import lombok.experimental.Delegate;
import net.fabricmc.loader.api.metadata.ModMetadata;

/**
 * @author xtrm
 * @since 0.1.0
 */
@RequiredArgsConstructor
public class ModMetadataDelegate implements ModMetadata {
    @Delegate
    private final ModMetadata delegate;
}
