

package net.fabricmc.loom.util.download;

import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class DownloadExecutor implements AutoCloseable {
	private final ExecutorService executorService;
	private final List<DownloadException> downloadExceptions = Collections.synchronizedList(new ArrayList<>());

	public DownloadExecutor(int threads) {
		executorService = Executors.newFixedThreadPool(threads);
	}

	void runAsync(DownloadRunner downloadRunner) {
		if (!downloadExceptions.isEmpty()) {
			return;
		}

		executorService.execute(() -> {
			try {
				downloadRunner.run();
			} catch (DownloadException e) {
				executorService.shutdownNow();
				downloadExceptions.add(e);
				throw new UncheckedIOException(e);
			}
		});
	}

	@Override
	public void close() throws DownloadException {
		executorService.shutdown();

		try {
			executorService.awaitTermination(1, TimeUnit.DAYS);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}

		if (!downloadExceptions.isEmpty()) {
			DownloadException downloadException = new DownloadException("Failed to download");

			for (DownloadException suppressed : downloadExceptions) {
				downloadException.addSuppressed(suppressed);
			}

			throw downloadException;
		}
	}

	@FunctionalInterface
	public interface DownloadRunner {
		void run() throws DownloadException;
	}
}
