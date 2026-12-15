# Java Practice

A personal Java learning repository for practicing core language concepts, object-oriented programming, the Java
Collections Framework, multithreading, exception handling, and coding exercises
from [Exercism](https://exercism.org/tracks/java).

The repository combines standalone examples with solutions synchronized from the Exercism Java track. Standalone
examples
use Java packages based on their source directories; Exercism sources retain their expected layout and default package.
This repository is intended for learning and experimentation rather than as a production library.

## Topics Covered

### Core Java

- Hello World and basic program structure
- Console input and output
- String operations and formatting
- `StringBuilder`, `StringBuffer`, and `StringJoiner`
- Arrays, jagged arrays, sorting, searching, copying, and comparison
- Java accessor and copy constructor patterns

### Java Collections

- Lists: `ArrayList`, `LinkedList`, `Stack`, and `Vector`
- Sets: `HashSet`, `LinkedHashSet`, and `TreeSet`
- Maps: `HashMap`, `LinkedHashMap`, `TreeMap`, and an LRU cache
- Queues: `Queue`, `Deque`, and `PriorityQueue`
- Generics, iterators, and list iterators
- `Comparable` and `Comparator`
- Concurrent collections, weak maps, and producer-consumer queues

### Object-Oriented Programming

- Abstract classes and interfaces
- Polymorphism and payment implementations
- Association, aggregation, and composition
- Deep object cloning
- `equals()`, `hashCode()`, and `toString()`

### Exceptions

- Exception chaining

### Multithreading

- Threads, `Runnable`, and thread methods
- Concurrency, daemon threads, race conditions, and `ThreadLocal`
- Concurrent file processing and producer-consumer patterns

### Exercism Java Solutions

The `solutions/java` directory contains exercise solutions synchronized from the Exercism Java track. These files are
intentionally left in Exercism's expected source layout and default package so they remain compatible with the exercise
tests and sync workflow.

Exercism provides language exercises with automated tests and community mentoring. Each exercise is designed to build a
specific Java concept while encouraging well-structured, idiomatic solutions.

## Repository Structure

```text
java-mastery/
├── collections/         # Collections examples organized by topic
│   ├── advanced/
│   ├── comparable/
│   ├── enum/             # Uses the valid Java package collections.enums
│   ├── generics/
│   ├── iterators/
│   ├── list/
│   ├── map/
│   ├── queue/
│   └── set/
├── core/                 # Console I/O, strings, arrays, and basic classes
├── exceptions/           # Exception-handling examples
├── multithreading/       # Threads and concurrency examples
├── oop/                  # Object-oriented programming examples
├── solutions/java/       # Solutions synced from the Exercism Java track
└── .github/workflows/    # GitHub Actions for solution pull requests
```

## Java Packages

Standalone Java examples declare packages that correspond to their source directories, for example `collections.list`,
`oop.abstraction`, and `multithreading.threadlocal`. The `collections/enum` directory maps to `collections.enums`
because
`enum` is a reserved Java keyword and cannot be used as a package name. Exercism solution files are excluded from this
convention to preserve their upstream exercise structure.

## Running the Examples

Use Java 17 or a compatible JDK.

From the repository root, compile an example into `out` and run it using its fully qualified class name:

```bash
mkdir -p out
javac -d out collections/list/ArrayListExample.java
java -cp out collections.list.ArrayListExample
```

For examples that use several source files in the same package, compile them together:

```bash
javac -d out oop/abstraction/*.java
java -cp out oop.abstraction.PaymentDemo
```

Exercism sources retain the default package and can be compiled separately when needed:

```bash
javac -d out solutions/java/two-fer/1/src/main/java/Twofer.java
```

## Exercism Workflow

Solutions are synchronized into this repository by the Exercism solution sync bot. Pull requests created for these
synced solutions are handled through the workflow in `.github/workflows/auto-merge.yml`.

To practice a new Exercism exercise locally:

1. Install the [Exercism CLI](https://exercism.org/docs/using/solving-exercises/working-locally).
2. Download the Java exercise:

   ```bash
   exercism download --exercise=<exercise-name> --track=java
   ```

3. Implement the solution and run the exercise tests.
4. Submit the exercise through Exercism:

   ```bash
   exercism submit <path-to-submitted-file>
   ```

## Requirements

- JDK 17 or newer
- A terminal
- Optional: the Exercism CLI

## Author

Created and maintained by [Kashyap Rupareliya](https://github.com/rupareliya-kashyap).
