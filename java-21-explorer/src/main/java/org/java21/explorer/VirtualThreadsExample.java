package org.java21.explorer;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class VirtualThreadsExample {

	public static void main(String[] args) {
		try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
			IntStream.rangeClosed(1, 10_000).forEach(i -> {
				executor.submit(() -> {
					System.out.println(i);
					try {
						Thread.sleep(Duration.ofSeconds(1));
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				});
			});
		}
	}

}
