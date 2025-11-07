# About

This project explores `java-17` features.

# JEP 356

Enhanced Pseudo-Random Number Generators. Legacy random classes, such as java.util.Random, SplittableRandom and SecureRandom now extend the new RandomGenerator interface.

# JEP 403

Strongly Encapsulate JDK Internals. This feature will prevent JDK users from accessing internal APIs, except for critical ones like sun.misc.Unsafe.

# JEP 409

Sealed Classes. This feature enables more fine-grained inheritance control in Java. Sealing allows classes and interfaces to define their permitted subtypes. In other words, a class or interface can define which classes can implement or extend it. It’s a useful feature for domain modeling, and increasing the security of libraries. The main motivation behind sealed classes is to have the possibility for a superclass to be widely accessible, but not widely extensible. The sealed feature introduces a couple of new modifiers and clauses in Java: sealed, non-sealed, and permits.

The canonical order applies to the field, methods, classes, and modules. Here’s a customary recommendation for field modifiers:

- Annotation
- public/protected/private
- static
- final
- transient
- volatile

The JLS makes a recommendation for specifying class modifiers:

- Annotation
- public/protected/private
- abstract
- static
- final
- strictfp

here’s the canonical order of modifiers for method declaration as recommended by JLS:

- Annotation
- public/protected/private
- abstract
- static
- final
- synchronized
- native
- strictfp

# JEP 414

Vector API. The Vector API deals with the SIMD (Single Instruction, Multiple Data) type of operation, meaning various sets of instructions executed in parallel. It leverages specialized CPU hardware that supports vector instructions and allows the execution of such instructions as pipelines.

# JEP 415

Context-Specific Deserialization Filters. With JEP 415, applications can configure context-specific and dynamically selected deserialization filters defined at the JVM level. Each deserialization operation will invoke such filters.
use this `--add-modules jdk.incubator.vector` in eclipse vm arguument