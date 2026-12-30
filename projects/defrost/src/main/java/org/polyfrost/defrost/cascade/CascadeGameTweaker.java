/*
 * This file is part of Defrost.
 *
 * Copyright (C) 2024 Polyfrost
 *   <https://polyfrost.org> <https://github.com/Polyfrost>
 *
 *   This program is free software: you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, version 3.
 *
 *   This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 *   You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package org.polyfrost.defrost.cascade;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;
import org.polyfrost.defrost.api.v0.tweak.transform.GameTransformer;

import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarInputStream;
import java.util.stream.Stream;

/**
 * A game tweak that looks for cascading tweaks in the mods directory.
 * <p>
 * To declare a cascading tweak, a mod must include a {@code Defrost-Cascade: true} entry in its
 * manifest.
 *
 * @author xtrm
 * @since 0.0.1
 */
public class CascadeGameTweaker implements GameTweak {
    private static final Logger LOGGER = LogManager.getLogger(CascadeGameTweaker.class);
    private static final String LOOKUP_FOLDER = "mods";
    private static final String LOOKUP_EXTENSION = ".jar";
    private static final String LOOKUP_MANIFEST_ENTRY = "Defrost-Cascade";

    @Override
    public void initialize(GameLauncher launcher) {
        Path launchDirectory = launcher.launchDirectory();

        Path modsDirectory = launchDirectory.resolve(LOOKUP_FOLDER);
        if (!Files.exists(modsDirectory)) {
            return;
        }

        try (Stream<Path> stream = Files.walk(modsDirectory, FileVisitOption.FOLLOW_LINKS)) {
            stream.filter(path -> path.toString().endsWith(LOOKUP_EXTENSION))
                    .peek(path -> LOGGER.trace("Found jarfile: {}", path.getFileName()))
                    .filter(CascadeGameTweaker::isCascadingFile)
                    .forEach(path -> {
                        LOGGER.debug("Found cascading Jar: {}", path.getFileName());
                        launcher.loader().classpath(path);
                    });
        } catch (IOException e) {
            LOGGER.error("Failed to list mods directory", e);
        }
    }

    @Override
    public Set<GameTransformer<?>> transformers() {
        return Collections.emptySet();
    }

    private static boolean isCascadingFile(Path path) {
        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            return false;
        }
        try (JarInputStream jis = new JarInputStream(Files.newInputStream(path))) {
            Attributes attributes = jis.getManifest().getMainAttributes();
            if (attributes == null) {
                return false;
            }
            return Boolean.parseBoolean(attributes.getValue(LOOKUP_MANIFEST_ENTRY));
        } catch (IOException e) {
            LOGGER.error("Failed to read Jar file: {}", path.getFileName(), e);
        }
        return false;
    }
}
