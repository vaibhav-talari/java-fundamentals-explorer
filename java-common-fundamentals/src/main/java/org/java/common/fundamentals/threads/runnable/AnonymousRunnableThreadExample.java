package org.java.common.fundamentals.threads.runnable;

public class AnonymousRunnableThreadExample {

	void main() {
		Runnable myRunnable = new Runnable() {
			public void run() {
				System.out
						.println("anonymous runnable thread example. thread name: " + Thread.currentThread().getName());
			}
		};

		Thread thread = new Thread(myRunnable);
		thread.start();
		System.out.println("run by main thread. name: " + Thread.currentThread().getName());
	}

}
