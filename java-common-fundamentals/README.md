# About

The project explores some common concepts related to Java such as multi-threading, logical operators etc.

# Thread

Two ways to create threads

- Create a subclass of Thread and override the `run()` method. Two ways to implement Thread subclass:
	- `extends` Thread class
	- Anonymous Thread class
- Pass an object that implements Runnable (java.lang.Runnable, method `start()`) to the Thread constructor. Three ways to implement Runnable:
	- Create a Java class that implements the Runnable interface.
	- Create an anonymous class that implements the Runnable interface.
	- Create a Java Lambda that implements the Runnable interface. 

When creating and starting a thread a common mistake is to call the run() method of the Thread instead of start(). ** Always start a thread with `start()`.
- The Thread.currentThread() method returns a reference to the Thread instance executing currentThread() . 
-  The JVM and/or operating system determines the order in which the threads are executed. This order does not have to be the same order in which they were started. 
- (Pause a Thread) A thread can pause itself by calling the static method Thread.sleep() . The sleep() takes a number of milliseconds as parameter.

A daemon thread in Java is a thread that does not keep the Java Virtual Machine (JVM) running if the main thread exits the application. A non-daemon thread will keep the JVM running even if the main thread exits the application. 
- You tell a Thread to be a daemon thread via its setDaemon() method.


# Virtual Thread

Java virtual threads are different from the original platform threads in that virtual threads are much more lightweight in terms of how many resources (RAM) they demand from the system to run. Java virtual threads are executed by platform threads. A platform thread can only execute one virtual thread at a time. While the virtual thread is being executed by a platform thread - the virtual thread is said to be mounted to that thread. 

# Executor Service

The Java ExecutorService interface, java.util.concurrent.ExecutorService, represents an asynchronous execution mechanism which is capable of executing tasks concurrently in the background

The implementation of the ExecutorService interface present in the java.util.concurrent package is a thread pool implementation. 

Since ExecutorService is an interface, you need to its implementations in order to make any use of it. The ExecutorService has the following implementation in the java.util.concurrent package:
- ThreadPoolExecutor
- ScheduledThreadPoolExecutor

An Executor is an interface in Java that provides a way of decoupling task submission from the mechanics of how each task will be run. Instead of manually creating and managing threads, you can delegate tasks to an Executor, which handles the details of executing tasks in the background.
- Task Submission Simplified: Instead of manually starting threads, you submit tasks (usually in the form of Runnable or Callable) to the Executor and let it decide when to execute them.
- Thread Management: Executors handle the creation, reuse, and management of threads internally, allowing you to focus on the logic of your tasks.

- The Runnable interface is very similar to the Callable interface. The Runnable interface represents a task that can be executed concurrently by a thread or an ExecutorService. 
- The Callable can only be executed by an ExecutorService.

The java.util.concurrent.ThreadPoolExecutor is an implementation of the ExecutorService interface. The ThreadPoolExecutor executes the given task (Callable or Runnable) using one of its internally pooled threads. 

The java.util.concurrent.ScheduledExecutorService is an ExecutorService which can schedule tasks to run after a delay, or to execute repeatedly with a fixed interval of time in between each execution. Tasks are executed asynchronously by a worker thread, and not by the thread handing the task to the ScheduledExecutorService. 


## Executor Shutdown

If your application is started via a main() method and your main thread exits your application, the application will keep running if you have an active ExexutorService in your application. The active threads inside this ExecutorService prevents the JVM from shutting down. 
# References
- https://jenkov.com/tutorials/java-concurrency/creating-and-starting-threads.html