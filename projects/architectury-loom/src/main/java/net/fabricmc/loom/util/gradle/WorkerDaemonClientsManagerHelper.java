

package net.fabricmc.loom.util.gradle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import org.gradle.api.Transformer;
import org.gradle.workers.internal.DaemonForkOptions;
import org.gradle.workers.internal.WorkerDaemonClientsManager;

public class WorkerDaemonClientsManagerHelper {
	public static final String MARKER_PROP = "fabric.loom.decompile.worker";

	public static boolean stopIdleJVM(WorkerDaemonClientsManager manager, String jvmMarkerValue) {
		AtomicBoolean stopped = new AtomicBoolean(false);

		/* Transformer<List<WorkerDaemonClient>, List<WorkerDaemonClient>> */
		Transformer<List<Object>, List<Object>> transformer = workerDaemonClients -> {
			for (Object /* WorkerDaemonClient */ client : workerDaemonClients) {
				DaemonForkOptions forkOptions = getForkOptions(client);
				Map<String, Object> systemProperties = forkOptions.getJavaForkOptions().getSystemProperties();

				if (systemProperties == null || !jvmMarkerValue.equals(systemProperties.get(MARKER_PROP))) {
					// Not the JVM we are looking for
					continue;
				}

				stopped.set(true);
				return Collections.singletonList(client);
			}

			return Collections.emptyList();
		};

		//noinspection unchecked
		manager.selectIdleClientsToStop((Transformer) transformer);

		return stopped.get();
	}

	private static DaemonForkOptions getForkOptions(Object /* WorkerDaemonClient */ client) {
		try {
			Method getForkOptionsMethod = client.getClass().getDeclaredMethod("getForkOptions");
			getForkOptionsMethod.setAccessible(true);
			return (DaemonForkOptions) getForkOptionsMethod.invoke(client);
		} catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}
}
