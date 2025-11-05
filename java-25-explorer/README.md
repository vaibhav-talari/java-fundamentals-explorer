# About

This project explores `Java 25` feature.

# JEP 512

Compact Source Files. These compact source files are ideal for teaching, scripting, and rapid prototyping, lowering the barrier to entry for new developers and reducing the learning curve.
```
void main() {
    System.out.println("Hello from Java 25!");
}
```

# JEP 513

Before JEP 513, Java constructors were required to invoke `super(…)` or `this(…)` as the very first statement, which often forced us to duplicate validation or initialization logic, or push it into static helper methods. With JEP 513, we can include code before the constructor invocation, allowing argument validation or shared setup to happen cleanly in one place, improving readability, fail-fast behavior, and object integrity without breaking Java’s construction rules.

# JEP 506

Scoped Values are designed to pass context across call chains in a safe, performant, and immutable way. They work particularly well with virtual threads and structured concurrency, offering an efficient alternative to ThreadLocal by avoiding memory leaks and synchronization overhead.

# JEP 510

JEP 510 standardizes access to widely used cryptographic primitives for deriving encryption keys from user passwords, reducing reliance on third-party libraries and enabling secure implementations out of the box.

# JEP 514

Ahead-of-Time Command-Line Ergonomics. JEP 514 is part of Project Leyden and introduces new JVM command-line flags (-XX:AOTCacheOutput=<file>) that disable dynamic features (like class loading and reflection) to evaluate how well an application could perform in a constrained runtime environment. 

# JEP 515

Ahead-of-Time Method Profiling. JEP 515 introduces method-level profiling that records which methods are called and how often, along with other execution characteristics. This data can be saved and reused to inform future optimizations, such as ahead-of-time (AOT) compilation. While Java 25 does not yet include an AOT compiler, this JEP lays critical groundwork for improving startup performance in future versions by enabling profile-guided optimizations.


# JEP 518

JFR Cooperative Sampling. JEP 518 allows applications to suggest safe sampling points to Java Flight Recorder. Cooperative sampling reduces overhead by aligning sampling with application-defined safe points, improving accuracy while minimizing disruption to performance-sensitive code.
# JEP 519

Compact Object Headers. JEP 519 reduces object header size on 64-bit architectures. This change shrinks the memory footprint of Java objects by using compact layouts for synchronization and identity data in object headers. It particularly benefits large heaps and microservice environments.

# JEP 520

JFR Method Timing and Tracing. JEP 520 improves observability by recording timing data for all method calls on a thread, not just sampled methods. This enables precise reconstruction of method call stacks and durations for time intervals, helping us analyze execution flow and concurrency behavior more thoroughly. It complements existing profiling features by offering richer, deterministic tracing data rather than probabilistic sampling.

# JEP 521

Generational Shenandoah. JEP 521 adds generational support to the Shenandoah garbage collector. Generational GC improves throughput and pause time performance by optimizing young-generation collection separately from long-lived objects. It brings Shenandoah in line with collectors like G1 and ZGC in terms of efficiency.


# References
- https://www.baeldung.com/java-25-features