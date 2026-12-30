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

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import lombok.SneakyThrows;
import org.polyfrost.defrost.api.v0.compat.CompatProvider;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.util.PathConverter;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

/**
 * @author xtrm
 * @since 0.0.1
 */
public class Initializer {
    @SneakyThrows
    public static void init(String[] args) {
        DefrostImpl defrostImpl = DefrostImpl.INSTANCE;
        if (defrostImpl.getAndSetInitialized()) {
            throw new UnsupportedOperationException("Cannot relaunch Defrost");
        }
        defrostImpl.initialize(args);
    }

    private static GameLauncher parseArguments(String[] args, Set<CompatProvider> providers) {
        OptionParser parser = new OptionParser();
        parser.allowsUnrecognizedOptions();

        OptionSpec<Path> gameDirOpt = parser.accepts("gameDir", "The game directory")
                .withRequiredArg()
                .withValuesConvertedBy(PathConverter.INSTANCE);
        for (CompatProvider provider : providers) {
            provider.populateArgumentParser(parser);
        }
        OptionSpec<String> rest = parser.nonOptions();

        OptionSet options = parser.parse(args);

        Path gameDir = options.valueOf(gameDirOpt);
        for (CompatProvider provider : providers) {
            provider.collectArgumentValues(options);
        }
        List<String> remainder = options.valuesOf(rest);

//        return new DefrostLauncher(gameDir, remainder);
        return null;
    }
}
