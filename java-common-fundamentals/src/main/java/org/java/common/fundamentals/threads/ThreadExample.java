package org.java.common.fundamentals.threads;

public class ThreadExample {

	void main() {
		MyThread threadExample = new MyThread();
		threadExample.start();
		System.out.println("run by main thread. thread name: " + Thread.currentThread().getName());
	}
}

class MyThread extends Thread {
	public void run() {
		System.out.println("class extends thread example. thread name: " + getName());
	}
}
