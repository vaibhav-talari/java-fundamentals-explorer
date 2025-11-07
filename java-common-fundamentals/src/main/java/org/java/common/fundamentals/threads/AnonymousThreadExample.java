package org.java.common.fundamentals.threads;

public class AnonymousThreadExample {

	void main() {
		Thread thread = new Thread() {
			public void run() {
				System.out.println("anonymous thread example. thread name: " + getName());
			}
		};
		thread.start();
		System.out.println("run by main thread. name: " + Thread.currentThread().getName());
	}

}
