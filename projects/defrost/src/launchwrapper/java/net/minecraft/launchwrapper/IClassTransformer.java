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

package net.minecraft.launchwrapper;

/**
 * Bridge LaunchWrapper API.
 * <p>
 * This interface is used to transform class bytes before they're loaded by the game.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/IClassTransformer.java">Mojang/LegacyLauncher</a>
 *
 * @author xtrm
 * @since 0.0.1
 */
@FunctionalInterface
public interface IClassTransformer {
    byte[] transform(String className, String remappedClassName, byte[] classfileBuffer);
}