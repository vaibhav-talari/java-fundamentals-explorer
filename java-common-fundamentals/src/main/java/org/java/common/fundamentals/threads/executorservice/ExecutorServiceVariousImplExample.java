package org.java.common.fundamentals.threads.executorservice;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceVariousImplExample {

	// different ways (not limited to this list) executor service can be
	// instantiated
	// A single-threaded executor that executes tasks sequentially.
	ExecutorService executorService1 = Executors.newSingleThreadExecutor();
	// A pool with a fixed number of threads. It will reuse the threads for task
	// execution
	ExecutorService executorService2 = Executors.newFixedThreadPool(10);
	// Allows tasks to be scheduled for execution at fixed intervals or after a
	// delay.
	ExecutorService executorService3 = Executors.newScheduledThreadPool(10);
	// virtual thread
	ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

	// example of using ThreadPoolExecutor
	int corePoolSize = 5;
	int maxPoolSize = 10;
	long keepAliveTime = 5000;

	ExecutorService threadPoolExecutor = new ThreadPoolExecutor(corePoolSize, maxPoolSize, keepAliveTime,
			TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>());

	ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);

	ScheduledFuture scheduledFuture = scheduledExecutorService.schedule(new Callable() {
		public Object call() throws Exception {
			System.out.println("Executed!");
			return "Called!";
		}
	}, 5, TimeUnit.SECONDS);

}
