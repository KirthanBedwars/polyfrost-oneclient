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

package org.polyfrost.defrost;

import lombok.Data;
import lombok.SneakyThrows;
import lombok.experimental.Accessors;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.api.v0.tweak.GameLoader;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * @author xtrm
 * @since 0.0.1
 */
@Accessors(fluent = true, chain = false)
public @Data class DefrostLauncherImpl implements GameLauncher {
    private final DefrostLoaderImpl classLoader;
    private String mainClass;
    private Path launchDirectory;
    private List<String> launchArguments;

    @SneakyThrows
    void launch() {
        Class<?> clazz = Class.forName(mainClass, true, null);
        Method method = clazz.getDeclaredMethod("main", String[].class);
        method.invoke(null, (Object) launchArguments.toArray(new String[0]));
    }

    @Override
    public void launchArguments(String... args) {
        Collections.addAll(launchArguments, args);
    }

    @Override
    public List<String> launchArguments() {
        return this.launchArguments;
    }

    @Override
    public GameLoader loader() {
        return classLoader;
    }
}
