

package net.fabricmc.loom.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.StringJoiner;

import org.gradle.api.Project;
import org.gradle.api.logging.LogLevel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.loom.nativeplatform.LoomNativePlatform;
import net.fabricmc.loom.nativeplatform.LoomNativePlatformException;

public record ProcessUtil(LogLevel logLevel) {
	private static final String EXPLORER_COMMAND = "C:\\Windows\\explorer.exe";
	private static final Logger LOGGER = LoggerFactory.getLogger(ProcessUtil.class);

	public static ProcessUtil create(Project project) {
		return new ProcessUtil(project.getGradle().getStartParameter().getLogLevel());
	}

	public String printWithParents(ProcessHandle handle) {
		String result = printWithParents(handle, 0).trim();

		if (logLevel != LogLevel.INFO && logLevel != LogLevel.DEBUG) {
			return "Run with --info or --debug to show arguments, may reveal sensitive info\n" + result;
		}

		return result;
	}

	private String printWithParents(ProcessHandle handle, int depth) {
		var lines = new ArrayList<String>();
		getWindowTitles(handle).ifPresent(titles -> lines.add("title: " + titles));
		lines.add("pid: " + handle.pid());
		handle.info().command().ifPresent(command -> lines.add("command: " + command));
		getProcessArguments(handle).ifPresent(arguments -> lines.add("arguments: " + arguments));
		handle.info().startInstant().ifPresent(instant -> lines.add("started at: " + instant));
		handle.info().user().ifPresent(user -> lines.add("user: " + user));
		handle.parent().ifPresent(parent -> lines.add("parent:\n" + printWithParents(parent, depth + 1)));

		StringBuilder sj = new StringBuilder();

		for (String line : lines) {
			sj.append("\t".repeat(depth)).append("- ").append(line).append('\n');
		}

		return sj.toString();
	}

	private Optional<String> getProcessArguments(ProcessHandle handle) {
		if (logLevel != LogLevel.INFO && logLevel != LogLevel.DEBUG) {
			return Optional.empty();
		}

		return handle.info().arguments().map(arr -> {
			String join = String.join(" ", arr);

			if (join.isBlank()) {
				return "";
			}

			return " " + join;
		});
	}

	private Optional<String> getWindowTitles(ProcessHandle processHandle) {
		if (processHandle.info().command().orElse("").equals(EXPLORER_COMMAND)) {
			// Explorer is a single process, so the window titles are not useful
			return Optional.empty();
		}

		List<String> titles;

		try {
			titles = LoomNativePlatform.getWindowTitlesForPid(processHandle.pid());
		} catch (LoomNativePlatformException e) {
			LOGGER.error("{}, Failed to query window title for pid {}", e.getMessage(), processHandle.pid());
			return Optional.empty();
		}

		if (titles.isEmpty()) {
			return Optional.empty();
		}

		final StringJoiner joiner = new StringJoiner(", ");

		for (String title : titles) {
			joiner.add("'" + title + "'");
		}

		return Optional.of(joiner.toString());
	}
}
