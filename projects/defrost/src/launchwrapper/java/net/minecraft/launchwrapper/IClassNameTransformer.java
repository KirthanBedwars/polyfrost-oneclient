

package net.minecraft.launchwrapper;

/**
 * Bridge LaunchWrapper API.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/IClassNameTransformer.java">Mojang/LegacyLauncher</a>
 *
 * @since 0.0.1
 */
public interface IClassNameTransformer {
    String unmapClassName(String mappedName);
    String remapClassName(String unmappedName);
}