

package net.fabricmc.loom.configuration.providers.minecraft;

import java.nio.file.Path;
import java.util.function.Function;

public enum SingleJarEnvType {
	CLIENT(MinecraftJar.Client::new, MinecraftJar.Type.CLIENT),
	SERVER(MinecraftJar.Server::new, MinecraftJar.Type.SERVER);

	private final Function<Path, MinecraftJar> jarFunction;
	private final MinecraftJar.Type type;

	SingleJarEnvType(Function<Path, MinecraftJar> jarFunction, MinecraftJar.Type type) {
		this.jarFunction = jarFunction;
		this.type = type;
	}

	public Function<Path, MinecraftJar> getJar() {
		return jarFunction;
	}

	public MinecraftJar.Type getType() {
		return type;
	}
}
