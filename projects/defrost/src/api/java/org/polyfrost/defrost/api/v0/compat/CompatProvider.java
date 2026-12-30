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

package org.polyfrost.defrost.api.v0.compat;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;

import java.util.Collection;
import java.util.Optional;

/**
 * @author xtrm
 * @since 0.0.1
 */
public interface CompatProvider {
    Collection<Package> provideImplementationPackages();

    void populateArgumentParser(OptionParser parser);

    void collectArgumentValues(OptionSet optionSet);

    Optional<GameTweak> provideTweaker();
}
