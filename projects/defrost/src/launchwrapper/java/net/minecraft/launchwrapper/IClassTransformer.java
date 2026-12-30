

package net.minecraft.launchwrapper;

/**
 * Bridge LaunchWrapper API.
 * <p>
 * This interface is used to transform class bytes before they're loaded by the game.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/IClassTransformer.java">Mojang/LegacyLauncher</a>
 *
 * @since 0.0.1
 */
@FunctionalInterface
public interface IClassTransformer {
    byte[] transform(String className, String remappedClassName, byte[] classfileBuffer);
}