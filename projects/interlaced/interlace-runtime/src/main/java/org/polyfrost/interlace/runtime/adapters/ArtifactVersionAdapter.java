package org.polyfrost.interlace.runtime.adapters;

import net.fabricmc.loader.api.metadata.ModDependency;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;

import javax.annotation.Nullable;

public class ArtifactVersionAdapter {
    public static ArtifactVersion fromFabricVersion(net.fabricmc.loader.api.Version version) {
        return new DefaultArtifactVersion(version.getFriendlyString());
    }

    public static @Nullable ArtifactVersion fromFabric(net.fabricmc.loader.api.metadata.ModDependency dependency) {
        if (dependency.getKind() != ModDependency.Kind.DEPENDS) {
            return null;
        }

        return new DefaultArtifactVersion(
                dependency.getModId(),
                true //TODO: implement
        );
    }
}
