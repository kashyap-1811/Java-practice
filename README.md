# Java Practice

A personal Java learning repository for practicing core language concepts, object-oriented programming, the Java Collections Framework, and coding exercises from [Exercism](https://exercism.org/tracks/java).

The repository combines standalone examples with solutions synchronized from the Exercism Java track. It is intended for learning and experimentation rather than as a production library.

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
- Iterators and list iterators
- `Comparable` and `Comparator`

### Object-Oriented Programming

- Abstract classes and interfaces
- Polymorphism and payment implementations
- Association, aggregation, and composition
- Deep object cloning
- `equals()`, `hashCode()`, and `toString()`

### Exercism Java Solutions

The `solutions/java` directory contains solutions synchronized from the Exercism Java track. Current exercises include:

- Core concepts: `lasagna`, `hello-world`, and `cars-assemble`
- Conditionals and comparisons: `leap`, `annalyns-infiltration`, and `booking-up-for-beauty`
- Data types and collections: `bird-watcher`, `secrets`, and `squeaky-clean`
- Classes and objects: `wizards-and-warriors`, `need-for-speed`, `remote-control-competition`
- Interfaces and polymorphism: `tim-from-marketing`, `football-match-reports`, and `logs-logs-logs`
- Problem-solving: `reverse-string`, `two-fer`, `dnd-character`, and `calculator-conundrum`

In total, this repository currently contains 29 Exercism Java exercise folders.

Exercism provides language exercises with automated tests and community mentoring. Each exercise is designed to build a specific Java concept while encouraging well-structured, idiomatic solutions.

## Repository Structure

```text
Java-practice/
├── 01-core-java/       # Console I/O, strings, arrays, and basic classes
├── 02-java-collections/ # List, set, map, queue, iterator, and sorting examples
├── 03-java-oop/        # Abstraction and object relationship examples
├── solutions/java/     # Solutions synced from the Exercism Java track
└── .github/workflows/  # GitHub Actions used to automate solution pull requests
```

## Running the Examples

Use Java 17 or a compatible JDK.

Run an example whose source file contains `main`:

```bash
javac 02-java-collections/map/LRU.java
java LRUDemo
```

For files containing multiple classes, compile them together with their directory:

```bash
javac 03-java-oop/abstraction/*.java
java PaymentDemo
```

Exercism exercise sources can be compiled directly when their exercise directory also contains the required supporting source files:

```bash
javac solutions/java/two-fer/1/src/main/java/Twofer.java
```

## Exercism Workflow

Solutions are synchronized into this repository by the Exercism solution sync bot. Pull requests created for these synced solutions are handled through the workflow in `.github/workflows/auto-merge.yml`.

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
