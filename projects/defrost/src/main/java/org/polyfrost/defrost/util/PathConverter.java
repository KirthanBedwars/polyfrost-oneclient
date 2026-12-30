

package org.polyfrost.defrost.util;

import joptsimple.ValueConverter;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @since 0.0.1
 */
public final class PathConverter implements ValueConverter<Path> {
    public static final PathConverter INSTANCE = new PathConverter();

    private PathConverter() {
    }

    @Override
    public Path convert(String value) {
        return Paths.get(value);
    }

    @Override
    public Class<Path> valueType() {
        return Path.class;
    }

    @Override
    public String valuePattern() {
        return null;
    }
}
