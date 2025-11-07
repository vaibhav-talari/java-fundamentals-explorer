package org.java.common.fundamentals.threads.virtual;

public class VirtualThreadsExample {

	void main() {
		Runnable runnable = () -> {
			System.out.println("virtual thread example. thread name: " + Thread.currentThread().getName());
		};

		Thread vThread = Thread.ofVirtual().name("virtual-thread-name").start(runnable);
		try {
			vThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("run by main thread. name: " + Thread.currentThread().getName());
	}

}
