# Java Data Structures & Algorithms

Java implementations of core data structures and algorithms, each backed
by unit tests. A personal project for learning DSA.

## Project structure

```
.
├── pom.xml
├── README.md
├── docs/
│   ├── constructor-en.md
│   └── constructor-ja.md
└── src
    ├── main/java/com/dsa/
    │   ├── linkedlist/
    │   │   └── Constructor.java
    │   └── doublylinkedlist/
    │       └── Constructor.java
    └── test/java/com/dsa/
        ├── linkedlist/
        │   └── ConstructorTest.java
        └── doublylinkedlist/
            └── ConstructorTest.java
```

Each data structure gets its own package under `com.dsa`
(e.g. `linkedlist`, `doublylinkedlist`, `stack`, `queue`, `tree`, `graph`).
Inside each package, every operation gets its own file — `Constructor.java`
first, then `Append.java`, `RemoveLast.java`, and so on as they're learned —
each with a matching test class under `src/test/java`.

## Requirements

- JDK 17+
- Maven 3.9+

## Build & test

```bash
mvn test
```

Runs the full JUnit 5 suite and prints a pass/fail summary.

## Documentation

Plain-English and JLPT N3-level Japanese walkthroughs of how the
constructor builds the first node:

- [docs/constructor-en.md](docs/constructor-en.md)
- [docs/constructor-ja.md](docs/constructor-ja.md)

## Progress

### Linked List (`com.dsa.linkedlist`)

- [x] `Constructor` — `getHead`/`getTail`/`getLength`, `printList`/`printAll`
- [ ] `Append`
- [ ] `Prepend`
- [ ] `RemoveLast`

### Doubly Linked List (`com.dsa.doublylinkedlist`)

- [x] `Constructor` — `getHead`/`getTail`/`getLength`, `printList`/`printAll`
- [ ] `Append`
- [ ] `Prepend`
- [ ] `RemoveLast`
- [ ] `RemoveFirst`

### Roadmap

- [ ] Arrays
- [ ] Stacks & Queues
- [ ] Trees (BST, traversals)
- [ ] Graphs (BFS/DFS)
- [ ] Sorting algorithms
- [ ] Searching algorithms
- [ ] Dynamic programming

## Testing approach

Each class has a corresponding JUnit 5 test class covering:
- State after construction
- Behavior of each public method (including edge cases like an empty list)
- Console output for print methods, captured via `System.setOut`

## License

Personal learning project.
