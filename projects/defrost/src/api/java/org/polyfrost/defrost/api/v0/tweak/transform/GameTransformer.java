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

package org.polyfrost.defrost.api.v0.tweak.transform;

import org.objectweb.asm.tree.ClassNode;

import java.util.function.Consumer;
import java.util.function.Predicate;

public interface GameTransformer<T> {
    /**
     * @return a consumer of {@link ClassNode} to be transformed
     */
    Consumer<T> getTransformer();

    /**
     * @return a predicate that matches the target name of the class to transform
     */
    Predicate<String> getTargetPredicate();

    /**
     * @return the type of transformation this transformer performs
     */
    TransformationType getType();
}
