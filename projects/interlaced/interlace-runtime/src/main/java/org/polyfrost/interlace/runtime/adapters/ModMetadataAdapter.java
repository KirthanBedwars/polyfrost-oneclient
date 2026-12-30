package org.polyfrost.interlace.runtime.adapters;

import net.fabricmc.loader.api.metadata.Person;
import net.minecraftforge.fml.common.ModMetadata;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModMetadataAdapter {
    public static ModMetadata fromFabric(net.fabricmc.loader.api.metadata.ModMetadata fabricMeta) {
        ModMetadata forgeMeta = new ModMetadata();
        forgeMeta.modId = fabricMeta.getId();
        forgeMeta.name = fabricMeta.getName();
        forgeMeta.description = fabricMeta.getDescription();
        forgeMeta.url = fabricMeta.getContact().get("homepage").orElse("");
        forgeMeta.logoFile = fabricMeta.getIconPath(128).orElse("");
        forgeMeta.version = fabricMeta.getVersion().getFriendlyString();
        forgeMeta.authorList = formatPersons(fabricMeta.getAuthors()).collect(Collectors.toList());
        forgeMeta.credits = formatPersons(fabricMeta.getContributors()).collect(Collectors.joining(", "));
        forgeMeta.screenshots = new String[0];
        forgeMeta.useDependencyInformation = true;
        forgeMeta.requiredMods = fabricMeta.getDependencies().stream()
                .map(ArtifactVersionAdapter::fromFabric)
                .collect(Collectors.toSet());
        return forgeMeta;
    }

    private static Stream<String> formatPersons(Collection<Person> collection) {
        return collection.stream().map(it -> {
            Map<String, String> contactMap = it.getContact().asMap();
            String person = it.getName();
            if (contactMap.containsKey("email")) {
                person += " <" + contactMap.get("email") + ">";
            }
            return person;
        });
    }
}
