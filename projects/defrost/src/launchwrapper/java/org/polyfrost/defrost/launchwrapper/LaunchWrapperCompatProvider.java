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

package org.polyfrost.defrost.launchwrapper;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.launchwrapper.Launch;
import org.polyfrost.defrost.util.PathConverter;
import org.polyfrost.defrost.api.v0.compat.CompatProvider;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;

import java.nio.file.Path;
import java.util.*;

/**
 * A Defrost {@link CompatProvider compatibility provider} that implements the LaunchWrapper compatibility layer.
 *
 * @author xtrm
 * @since 0.0.1
 */
public class LaunchWrapperCompatProvider implements CompatProvider {
    private static final String DEFAULT_TWEAK_CLASS = "no.tweak.class.provided";
    private OptionSpec<String> versionOpt;
    private OptionSpec<Path> assetsDirOpt;
    private OptionSpec<String> tweakClassOpt;
    private GameTweak wrappedTweaker;

    @Override
    public Collection<Package> provideImplementationPackages() {
        return Collections.singleton(Launch.class.getPackage());
    }

    @Override
    public void populateArgumentParser(OptionParser parser) {
        versionOpt = parser.accepts("version", "The game version")
                .withRequiredArg();
        assetsDirOpt = parser.accepts("assetsDir", "The assets directory")
                .withRequiredArg()
                .withValuesConvertedBy(PathConverter.INSTANCE);
        tweakClassOpt = parser.accepts("tweakClass", "Tweak classes to load")
                .withRequiredArg()
                .defaultsTo(DEFAULT_TWEAK_CLASS);
    }

    @Override
    public void collectArgumentValues(OptionSet optionSet) {
        String version = optionSet.valueOf(versionOpt);
        Path assetsDir = optionSet.valueOf(assetsDirOpt);

        Launch.assetsDir = assetsDir.toFile();

        this.wrappedTweaker = new LaunchWrapperGameTweaker(version, new ArrayList<>(optionSet.valuesOf(tweakClassOpt)));
    }

    @Override
    public Optional<GameTweak> provideTweaker() {
        return Optional.of(this.wrappedTweaker);
    }
}
