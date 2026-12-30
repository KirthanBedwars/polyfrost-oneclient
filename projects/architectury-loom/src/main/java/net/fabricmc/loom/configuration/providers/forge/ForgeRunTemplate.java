

package net.fabricmc.loom.configuration.providers.forge;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.gradle.api.Named;

import net.fabricmc.loom.configuration.ide.RunConfigSettings;
import net.fabricmc.loom.util.Constants;
import net.fabricmc.loom.util.function.CollectionUtil;

public record ForgeRunTemplate(
		String name,
		String main,
		List<ConfigValue> args,
		List<ConfigValue> jvmArgs,
		Map<String, ConfigValue> env,
		Map<String, ConfigValue> props
) implements Named {
	public static final Codec<ForgeRunTemplate> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.optionalFieldOf("name", "") // note: empty is used since DFU crashes with null
					.forGetter(ForgeRunTemplate::name),
			Codec.STRING.fieldOf("main")
					.forGetter(ForgeRunTemplate::main),
			ConfigValue.CODEC.listOf().optionalFieldOf("args", List.of())
					.forGetter(ForgeRunTemplate::args),
			ConfigValue.CODEC.listOf().optionalFieldOf("jvmArgs", List.of())
					.forGetter(ForgeRunTemplate::jvmArgs),
			Codec.unboundedMap(Codec.STRING, ConfigValue.CODEC).optionalFieldOf("env", Map.of())
					.forGetter(ForgeRunTemplate::env),
			Codec.unboundedMap(Codec.STRING, ConfigValue.CODEC).optionalFieldOf("props", Map.of())
					.forGetter(ForgeRunTemplate::props)
	).apply(instance, ForgeRunTemplate::new));

	public static final Codec<Map<String, ForgeRunTemplate>> MAP_CODEC = Codec.unboundedMap(Codec.STRING, CODEC)
			.xmap(
					map -> {
						final Map<String, ForgeRunTemplate> newMap = new HashMap<>(map);

						// Iterate through all templates and fill in empty names.
						// The NeoForge format doesn't include the name property, so we'll use the map keys
						// as a replacement.
						for (Map.Entry<String, ForgeRunTemplate> entry : newMap.entrySet()) {
							final ForgeRunTemplate template = entry.getValue();

							if (template.name.isEmpty()) {
								final ForgeRunTemplate completed = new ForgeRunTemplate(
										entry.getKey(),
										template.main,
										template.args,
										template.jvmArgs,
										template.env,
										template.props
								);

								entry.setValue(completed);
							}
						}

						return newMap;
					},
					Function.identity()
			);

	@Override
	public String getName() {
		return name;
	}

	public void applyTo(RunConfigSettings settings, ConfigValue.Resolver configValueResolver) {
		if (settings.getDefaultMainClass().equals(Constants.Forge.UNDETERMINED_MAIN_CLASS)) {
			settings.defaultMainClass(main);
		}

		settings.vmArgs(CollectionUtil.map(jvmArgs, value -> value.resolve(configValueResolver)));

		env.forEach((key, value) -> {
			String resolved = value.resolve(configValueResolver);
			settings.getEnvironmentVariables().putIfAbsent(key, resolved);
		});

		// Add MOD_CLASSES, this is something that ForgeGradle does
		settings.getEnvironmentVariables().computeIfAbsent("MOD_CLASSES", $ -> ConfigValue.of("{source_roots}").resolve(configValueResolver));

		final ForgeProvider forgeProvider = settings.getExtension().getForgeProvider();

		if (settings.getExtension().isForge() && forgeProvider.getVersion().getMajorVersion() >= Constants.Forge.MIN_UNION_RELAUNCHER_VERSION) {
			settings.defaultMainClass(Constants.Forge.UNION_RELAUNCHER_MAIN_CLASS);
			settings.property(Constants.Forge.UNION_RELAUNCHER_MAIN_CLASS_PROPERTY, main);
		}
	}
}
