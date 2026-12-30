package org.polyfrost.interlace.runtime.adapters;

import lombok.Builder;
import lombok.Data;
import lombok.SneakyThrows;
import lombok.experimental.Accessors;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.metadata.ModDependency;
import net.fabricmc.loader.api.metadata.version.VersionInterval;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.minecraftforge.fml.common.MetadataCollection;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.versioning.Restriction;
import net.minecraftforge.fml.common.versioning.VersionRange;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.security.cert.Certificate;
import java.util.*;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

@Builder
public @Data class ModContainerAdapter implements ModContainer {
    private final String modId;
    private final String name;
    private final String version;
    private final File source;
    private final ModMetadata metadata;
    private final Set<ArtifactVersion> requirements;
    private final List<ArtifactVersion> dependencies;
    private final List<ArtifactVersion> dependants;
    private final String sortingRules;
    private final Object mod;
    private final ArtifactVersion processedVersion;
    private final boolean immutable;
    private final String displayVersion;
    @Accessors(fluent = true)
    private final VersionRange acceptableMinecraftVersionRange;
    private final Certificate signingCertificate = null; // not planned
    private final Map<String, String> customModProperties;
    private final Class<?> customResourcePackClass;
    private final Map<String, String> sharedModDescriptor;
    @Accessors(fluent = true)
    private final Disableable canBeDisabled = Disableable.NEVER; // not planned
    private final String guiClassName;
    private final List<String> ownedPackages;
    private final URL updateUrl = null; //TODO: implement

    @Override
    public void bindMetadata(MetadataCollection mc) {
        unimplemented();
    }

    @Override
    public void setEnabledState(boolean enabled) {
        unimplemented();
    }

    @Override
    public boolean matches(Object mod) {
        return mod == this.mod;
    }

    @Override
    public boolean shouldLoadInEnvironment() {
        return false;
    }

    @SneakyThrows
    public static ModContainer fromFabric(net.fabricmc.loader.api.ModContainer modContainer) {
        File sourcePath = modContainer.getRootPaths().stream()
                .findFirst()
                .map(Path::toFile)
                .orElse(null);
        net.fabricmc.loader.api.metadata.ModMetadata metadata = modContainer.getMetadata();
        return ModContainerAdapter.builder()
                .modId(metadata.getId())
                .name(metadata.getName())
                .version(metadata.getVersion().toString())
                .source(sourcePath)
                .metadata(ModMetadataAdapter.fromFabric(metadata))
                .requirements(new HashSet<>())
                .dependencies(new ArrayList<>()) //TODO
                .dependants(new ArrayList<>()) //TODO
                .sortingRules("")
                .mod(modContainer)
                .processedVersion(null)
                .immutable(true)
                .displayVersion(modContainer.getMetadata().getVersion().toString())
                .acceptableMinecraftVersionRange(modContainer.getMetadata().getDependencies().stream()
                        .filter(it -> it.getModId().equals("minecraft"))
                        .findFirst()
                        .map(ModContainerAdapter::createRange)
                        .orElse(VersionRange.createFromVersionSpec(
                                FabricLoaderImpl.INSTANCE.getGameProvider().getRawGameVersion()
                        ))
                ).customModProperties(new HashMap<>())
                .customResourcePackClass(null)
                .sharedModDescriptor(new HashMap<>())
                .guiClassName(null)
                .ownedPackages(Collections.emptyList())
                .build();
    }

    private static VersionRange createRange(ModDependency dependency) {
        List<Restriction> restrictions = new ArrayList<>();
        for (VersionInterval interval : dependency.getVersionIntervals()) {
            Version min = interval.getMin();
            ArtifactVersion minVer = ArtifactVersionAdapter.fromFabricVersion(min);
            Version max = interval.getMax();
            ArtifactVersion maxVer = ArtifactVersionAdapter.fromFabricVersion(max);
            restrictions.add(new Restriction(minVer, interval.isMinInclusive(), maxVer, interval.isMaxInclusive()));
        }
        return VersionRange.newRange(null, restrictions);
    }
}
