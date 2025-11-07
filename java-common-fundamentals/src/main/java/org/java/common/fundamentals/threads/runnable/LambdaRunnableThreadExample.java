package org.java.common.fundamentals.threads.runnable;

public class LambdaRunnableThreadExample {

	void main() {
		Runnable runnable = () -> {
			System.out.println("lambda runnable thread example. thread name: " + Thread.currentThread().getName());
		};
		Thread thread = new Thread(runnable);
		thread.start();
		System.out.println("run by main thread. name: " + Thread.currentThread().getName());
	}

}
