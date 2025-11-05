# About

This project explores `Java 21` feature.

# JEP 440

Record Patterns. This JEP extends the existing pattern-matching feature to destructure the record class instances, which enables writing sophisticated data queries. Moreover, this JEP adds support for nested patterns for more composable data queries.

# JEP 441

Pattern Matching for switch. The main goal of this feature is to allow patterns in switch case labels and improve the expressiveness of switch statements and expressions. Besides, there is also an enhancement to handle NullPointerException by allowing a null case label.

# JEP 444

Virtual Threads. Virtual threads are lightweight threads with the purpose of reducing the effort of developing high-concurrent applications. Traditional threads, also called platform threads, are thin wrappers around OS threads. One of the major issues with platform threads is that they run the code on the OS thread and capture the OS thread throughout its lifetime. There is a limit to the number of OS threads, and this creates a scalability bottleneck.

Like platform threads, a virtual thread is also an instance of java.lang.Thread class, but it isn’t tied to a specific OS thread. It runs the code on a specific OS thread but does not capture the thread for an entire lifetime. Therefore, many virtual threads can share OS threads to run their code.

Java 21 introduced two notable changes to the virtual threads:

- Virtual threads now always support thread-local variables.
- Virtual threads are created through the Thread.Builder APIs are also monitored through their lifetime and observable in the new thread dump

# JEP 431

Sequenced Collections. Java 21 introduced three new interfaces to represent sequenced collections, sequenced sets, and sequenced maps.

# JEP 452

Key Encapsulation Mechanism API. Key encapsulation is a technique to secure symmetric keys using asymmetric keys or public key cryptography.

The traditional approach uses a public key to secure a randomly generated symmetric key. However, this approach requires padding, which is difficult to prove secure.

A key encapsulation mechanism (KEM) uses the public key to derive the symmetric key that doesn’t require any padding.

Java 21 has introduced a new KEM API to enable applications to use KEM algorithms.


# Reference
- https://www.baeldung.com/java-lts-21-new-features

