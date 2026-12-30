

package net.fabricmc.loom.configuration.ide;

import javax.inject.Inject;

import org.gradle.api.Project;
import org.gradle.plugins.ide.idea.model.IdeaModel;

public abstract class IdeConfiguration implements Runnable {
	@Inject
	protected abstract Project getProject();

	@Override
	public void run() {
		IdeaModel ideaModel = (IdeaModel) getProject().getExtensions().getByName("idea");

		ideaModel.getModule().getExcludeDirs().addAll(getProject().files(".gradle", "build", ".idea", "out").getFiles());
		ideaModel.getModule().setDownloadJavadoc(true);
		ideaModel.getModule().setDownloadSources(true);
		ideaModel.getModule().setInheritOutputDirs(true);
	}
}
