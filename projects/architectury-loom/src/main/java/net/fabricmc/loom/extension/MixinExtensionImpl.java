

package net.fabricmc.loom.extension;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.inject.Inject;

import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.UnknownTaskException;
import org.gradle.api.artifacts.Configuration;
import org.gradle.api.plugins.BasePluginExtension;
import org.gradle.api.plugins.JavaPluginExtension;
import org.gradle.api.provider.Property;
import org.gradle.api.provider.Provider;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.SourceSet;
import org.gradle.api.tasks.util.PatternSet;
import org.jetbrains.annotations.NotNull;

public class MixinExtensionImpl extends MixinExtensionApiImpl implements MixinExtension {
	private boolean isDefault;
	private final Property<String> defaultRefmapName;

	@Inject
	public MixinExtensionImpl(Project project) {
		super(project);
		this.isDefault = true;
		this.defaultRefmapName = project.getObjects().property(String.class)
				.convention(project.provider(this::getDefaultMixinRefmapName));
	}

	@Override
	public Property<String> getDefaultRefmapName() {
		if (!super.getUseLegacyMixinAp().get()) throw new IllegalStateException("You need to set useLegacyMixinAp = true to configure Mixin annotation processor.");

		return defaultRefmapName;
	}

	private String getDefaultMixinRefmapName() {
		String defaultRefmapName = project.getExtensions().getByType(BasePluginExtension.class).getArchivesName().get() + "-refmap.json";

		if (project.getRootProject() != project) {
			final String archivesName = project.getExtensions().getByType(BasePluginExtension.class).getArchivesName().get();
			final String path = project.getPath().substring(1).replace(':', '_');
			defaultRefmapName = "%s-%s-refmap.json".formatted(archivesName, path);
		}

		project.getLogger().info("Could not find refmap definition, will be using default name: " + defaultRefmapName);
		return defaultRefmapName;
	}

	@Override
	protected PatternSet add0(SourceSet sourceSet, Provider<String> refmapName) {
		if (!super.getUseLegacyMixinAp().get()) throw new IllegalStateException("You need to set useLegacyMixinAp = true to configure Mixin annotation processor.");

		PatternSet pattern = new PatternSet().setIncludes(Collections.singletonList("**/*.json"));
		MixinExtension.setMixinInformationContainer(sourceSet, new MixinExtension.MixinInformationContainer(sourceSet, refmapName, pattern));

		isDefault = false;

		return pattern;
	}

	@Override
	@NotNull
	public Stream<SourceSet> getMixinSourceSetsStream() {
		return project.getExtensions().getByType(JavaPluginExtension.class).getSourceSets().stream()
				.filter(sourceSet -> MixinExtension.getMixinInformationContainer(sourceSet) != null);
	}

	@Override
	@NotNull
	public Stream<Configuration> getApConfigurationsStream(Function<SourceSet, String> getApConfigNameFunc) {
		return getMixinSourceSetsStream()
				.map(sourceSet -> project.getConfigurations().getByName(getApConfigNameFunc.apply(sourceSet)));
	}

	@Override
	@NotNull
	public Stream<Map.Entry<SourceSet, Task>> getInvokerTasksStream(String compileTaskLanguage) {
		return getMixinSourceSetsStream()
				.flatMap(sourceSet -> {
					try {
						Task task = project.getTasks().getByName(sourceSet.getCompileTaskName(compileTaskLanguage));
						return Stream.of(new AbstractMap.SimpleEntry<>(sourceSet, task));
					} catch (UnknownTaskException ignored) {
						return Stream.empty();
					}
				});
	}

	@Override
	@NotNull
	@Input
	public Collection<SourceSet> getMixinSourceSets() {
		return getMixinSourceSetsStream().collect(Collectors.toList());
	}

	@Override
	public void init() {
		if (isDefault) {
			initDefault();
		}

		isDefault = false;
	}

	private void initDefault() {
		project.getExtensions().getByType(JavaPluginExtension.class).getSourceSets().forEach(sourceSet -> {
			if (sourceSet.getName().equals("main")) {
				add(sourceSet);
			} else {
				add(sourceSet, sourceSet.getName() + "-" + getDefaultRefmapName().get());
			}
		});
	}
}
