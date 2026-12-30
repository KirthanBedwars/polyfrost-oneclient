package org.polyfrost.interlace.game.metadata;

import lombok.SneakyThrows;
import net.fabricmc.loader.api.metadata.CustomValue;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.impl.lib.gson.JsonReader;

import java.io.StringReader;
import java.util.Collections;
import java.util.Map;

/**
 * @author xtrm
 * @since 0.1.0
 */
public class InterlacedModMetadata extends ModMetadataDelegate {
    private static final String HOLDER_JSON = "{ \"badges\": [ \"library\" ] }";
    private static final String SUBMODULE_JSON = "{ \"badges\": [ \"library\" ], \"parent\": { \"id\": \"interlace-holder\", \"name\": \"Interlace\", \"description\": \"A Fabric Loader extension to support a subset of Legacy MinecraftForge apis.\", \"badges\": [ \"library\" ] }}";

    private final Map<String, CustomValue> customValueMap;
    private final boolean isOriginal;

    public InterlacedModMetadata(ModMetadata delegate) {
        this(delegate, false, buildCustomValueMap(delegate, false));
    }

    public InterlacedModMetadata(ModMetadata delegate, boolean isOriginal) {
        this(delegate, isOriginal, buildCustomValueMap(delegate, isOriginal));
    }

    public InterlacedModMetadata(ModMetadata delegate, boolean isOriginal, Map<String, CustomValue> customValueMap) {
        super(delegate);
        this.isOriginal = isOriginal;
        this.customValueMap = customValueMap;
    }

    @Override
    public boolean containsCustomElement(String key) {
        return containsCustomValue(key);
    }

    @Override
    public boolean containsCustomValue(String key) {
        return getCustomValues().containsKey(key);
    }

    @Override
    public CustomValue getCustomValue(String key) {
        return getCustomValues().get(key);
    }

    @Override
    public Map<String, CustomValue> getCustomValues() {
        return customValueMap;
    }

    @SneakyThrows
    private static Map<String, CustomValue> buildCustomValueMap(ModMetadata delegate, boolean isOriginal) {
        String value = isOriginal ? HOLDER_JSON : SUBMODULE_JSON;
        return Collections.singletonMap(
                "modmenu",
                CustomValueAccessor.parseJson(new JsonReader(new StringReader(value)))
        );
    }
}
