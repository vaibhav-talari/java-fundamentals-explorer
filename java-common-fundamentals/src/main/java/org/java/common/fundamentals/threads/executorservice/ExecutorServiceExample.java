package org.java.common.fundamentals.threads.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {

	void main() {
		ExecutorService executorService = Executors.newFixedThreadPool(10);

		executorService.execute(new Runnable() {
			public void run() {
				System.out.println("executor service example. thread name: " + Thread.currentThread().getName());
			}
		});

		executorService.shutdown();
	}

}
