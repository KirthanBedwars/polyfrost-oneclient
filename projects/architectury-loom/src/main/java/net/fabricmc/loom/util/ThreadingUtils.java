

package net.fabricmc.loom.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.google.common.base.Stopwatch;

public class ThreadingUtils {
	public static <T> void run(T[] values, UnsafeConsumer<T> action) {
		run(Arrays.stream(values)
				.<UnsafeRunnable>map(t -> () -> action.accept(t))
				.collect(Collectors.toList()));
	}

	public static <T> void run(Collection<T> values, UnsafeConsumer<T> action) {
		run(values.stream()
				.<UnsafeRunnable>map(t -> () -> action.accept(t))
				.collect(Collectors.toList()));
	}

	public static void run(UnsafeRunnable... jobs) {
		run(Arrays.asList(jobs));
	}

	public static void run(Collection<UnsafeRunnable> jobs) {
		try {
			ExecutorService service = Executors.newFixedThreadPool(Math.max(1, Math.min(jobs.size(), Runtime.getRuntime().availableProcessors())));
			List<Future<?>> futures = new LinkedList<>();

			for (UnsafeRunnable runnable : jobs) {
				futures.add(service.submit(() -> {
					try {
						runnable.run();
					} catch (Throwable throwable) {
						throw new RuntimeException(throwable);
					}
				}));
			}

			for (Future<?> future : futures) {
				future.get();
			}

			service.shutdownNow();
		} catch (InterruptedException | ExecutionException e) {
			throw new RuntimeException(e);
		}
	}

	public static <T, R> List<R> get(Collection<T> values, Function<T, R> action) {
		return get(values.stream()
				.<UnsafeCallable<R>>map(t -> () -> action.apply(t))
				.collect(Collectors.toList()));
	}

	@SafeVarargs
	public static <T> List<T> get(UnsafeCallable<T>... jobs) {
		return get(Arrays.asList(jobs));
	}

	public static <T> List<T> get(Collection<UnsafeCallable<T>> jobs) {
		try {
			ExecutorService service = Executors.newFixedThreadPool(Math.max(1, Math.min(jobs.size(), Runtime.getRuntime().availableProcessors())));
			List<Future<T>> futures = new LinkedList<>();
			List<T> result = new ArrayList<>();

			for (UnsafeCallable<T> runnable : jobs) {
				futures.add(service.submit(() -> {
					try {
						return runnable.call();
					} catch (Throwable throwable) {
						throw new RuntimeException(throwable);
					}
				}));
			}

			for (Future<T> future : futures) {
				result.add(future.get());
			}

			service.shutdownNow();
			return result;
		} catch (InterruptedException | ExecutionException e) {
			throw new RuntimeException(e);
		}
	}

	public interface UnsafeRunnable {
		void run() throws Throwable;
	}

	public interface UnsafeCallable<T> {
		T call() throws Throwable;
	}

	public interface UnsafeConsumer<T> {
		void accept(T value) throws Throwable;
	}

	public static TaskCompleter taskCompleter() {
		return new TaskCompleter();
	}

	public static class TaskCompleter implements Function<Throwable, Void> {
		Stopwatch stopwatch = Stopwatch.createUnstarted();
		List<CompletableFuture<?>> tasks = new ArrayList<>();
		ExecutorService service = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors()));
		List<UnsafeConsumer<Stopwatch>> completionListener = new ArrayList<>();

		public TaskCompleter add(UnsafeRunnable job) {
			if (!stopwatch.isRunning()) {
				stopwatch.start();
			}

			tasks.add(CompletableFuture.runAsync(() -> {
				try {
					job.run();
				} catch (Throwable throwable) {
					throw new RuntimeException(throwable);
				}
			}, service).exceptionally(this));

			return this;
		}

		public TaskCompleter onComplete(UnsafeConsumer<Stopwatch> consumer) {
			completionListener.add(consumer);
			return this;
		}

		public void complete() {
			try {
				CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).exceptionally(this).get();
				service.shutdownNow();

				if (stopwatch.isRunning()) {
					stopwatch.stop();
				}
			} catch (Throwable e) {
				throw new RuntimeException(e);
			} finally {
				try {
					for (UnsafeConsumer<Stopwatch> consumer : completionListener) {
						consumer.accept(stopwatch);
					}
				} catch (Throwable e) {
					e.printStackTrace();
				}
			}
		}

		@Override
		public Void apply(Throwable throwable) {
			throwable.printStackTrace();
			return null;
		}
	}
}
