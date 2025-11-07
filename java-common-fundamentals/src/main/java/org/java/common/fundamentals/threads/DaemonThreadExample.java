package org.java.common.fundamentals.threads;

public class DaemonThreadExample {

	void main() {
		Thread thread = new Thread(new Runnable() {
			@Override
			public void run() {
				System.out.println("Daemon Thread running.");
			}
		});

		thread.setDaemon(true);
		thread.start();

		try {
			thread.join();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

}
