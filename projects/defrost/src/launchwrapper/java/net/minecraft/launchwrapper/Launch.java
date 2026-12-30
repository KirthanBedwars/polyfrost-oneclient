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

import org.polyfrost.defrost.kickstart.Kickstart;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Bridge LaunchWrapper API.
 * <p>
 * This class contains static fields that are used to store information about the game's environment.
 * <p>
 * They are initialized by Defrost's initialization code before calling any external code.
 *
 * @author xtrm
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/Launch.java">Mojang/LegacyLauncher</a>
 * @since 0.0.1
 */
public class Launch {
    public static LaunchClassLoader classLoader = null;
    public static Map<String, Object> blackboard = new HashMap<>();
    public static File minecraftHome = new File(".");
    public static File assetsDir = new File(minecraftHome, "assets");

    public static void main(String[] args) {
        Kickstart.main(args);
    }
}
