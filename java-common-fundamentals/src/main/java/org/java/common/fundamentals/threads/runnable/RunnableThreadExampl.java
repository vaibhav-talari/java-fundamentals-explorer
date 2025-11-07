package org.java.common.fundamentals.threads.runnable;

public class RunnableThreadExampl {

	void main() {
		Runnable runnable = new RunnableThread();

		Thread thread = new Thread(runnable);
		thread.start();
		System.out.println("run by main thread. name: " + Thread.currentThread().getName());
	}
}

class RunnableThread implements Runnable {

	@Override
	public void run() {
		System.out.println("class implements runnable. thread name: " + Thread.currentThread().getName());
	}

}