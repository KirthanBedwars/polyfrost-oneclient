package org.polyfrost.interlace.game.metadata;

import net.fabricmc.loader.api.metadata.CustomValue;
import net.fabricmc.loader.impl.lib.gson.JsonReader;
import net.fabricmc.loader.impl.metadata.ParseMetadataException;

import java.io.IOException;
import java.lang.reflect.Method;

/**
 * @author xtrm
 * @since 0.1.0
 */
public class CustomValueAccessor {
    private static final Method readCustomValue;

    @SuppressWarnings("ConstantValue")
    public static CustomValue parseJson(JsonReader jsonReader) throws ParseMetadataException, IOException {
        try {
            return (CustomValue) readCustomValue.invoke(null, jsonReader);
        } catch (Throwable throwable) {
            if (throwable instanceof IOException)
                throw (IOException) throwable;
            if (throwable instanceof ParseMetadataException)
                throw (ParseMetadataException) throwable;
            throw new RuntimeException(throwable);
        }
    }

    static {
        try {
            Class<?> clazz = Class.forName("net.fabricmc.loader.impl.metadata.CustomValueImpl");
            readCustomValue = clazz.getDeclaredMethod("readCustomValue", JsonReader.class);
            readCustomValue.setAccessible(true);
        } catch (NoSuchMethodException | ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
