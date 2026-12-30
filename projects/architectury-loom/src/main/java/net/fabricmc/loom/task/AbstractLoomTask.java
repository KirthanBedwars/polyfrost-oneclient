

package net.fabricmc.loom.task;

import org.gradle.api.DefaultTask;
import org.gradle.api.tasks.Internal;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.util.Constants;

public abstract class AbstractLoomTask extends DefaultTask {
	public AbstractLoomTask() {
		setGroup(Constants.TaskGroup.FABRIC);
	}

	@Internal
	protected LoomGradleExtension getExtension() {
		return LoomGradleExtension.get(getProject());
	}
}
