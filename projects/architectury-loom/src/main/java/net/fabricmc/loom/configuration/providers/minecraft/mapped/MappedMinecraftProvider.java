

package net.fabricmc.loom.configuration.providers.minecraft.mapped;

import java.nio.file.Path;
import java.util.List;

import net.fabricmc.loom.configuration.providers.minecraft.MinecraftJar;
import net.fabricmc.loom.configuration.providers.minecraft.SingleJarEnvType;

public interface MappedMinecraftProvider {
	default List<Path> getMinecraftJarPaths() {
		return getMinecraftJars().stream().map(MinecraftJar::getPath).toList();
	}

	List<MinecraftJar> getMinecraftJars();

	interface ProviderImpl extends MappedMinecraftProvider {
		Path getJar(MinecraftJar.Type type);
	}

	interface Merged extends ProviderImpl {
		default MinecraftJar getMergedJar() {
			return new MinecraftJar.Merged(getJar(MinecraftJar.Type.MERGED));
		}

		@Override
		default List<MinecraftJar> getMinecraftJars() {
			return List.of(getMergedJar());
		}
	}

	interface Split extends ProviderImpl {
		default MinecraftJar getCommonJar() {
			return new MinecraftJar.Common(getJar(MinecraftJar.Type.COMMON));
		}

		default MinecraftJar getClientOnlyJar() {
			return new MinecraftJar.ClientOnly(getJar(MinecraftJar.Type.CLIENT_ONLY));
		}

		@Override
		default List<MinecraftJar> getMinecraftJars() {
			return List.of(getCommonJar(), getClientOnlyJar());
		}
	}

	interface SingleJar extends ProviderImpl {
		SingleJarEnvType env();

		default MinecraftJar.Type envType() {
			return env().getType();
		}

		default MinecraftJar getEnvOnlyJar() {
			return env().getJar().apply(getJar(env().getType()));
		}

		@Override
		default List<MinecraftJar> getMinecraftJars() {
			return List.of(getEnvOnlyJar());
		}
	}
}
