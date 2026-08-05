# Job Hunting — Java Data Structures & Algorithms

A portfolio project for interview prep: Java implementations of core data
structures and algorithms, each backed by unit tests. Built while learning
DSA, with the goal of having a clean, tested GitHub repo to show employers.

## Project structure

```
.
├── pom.xml
├── README.md
└── src
    ├── main/java/com/jobhunting/dsa/
    │   └── linkedlist/
    │       └── LinkedList.java
    └── test/java/com/jobhunting/dsa/
        └── linkedlist/
            └── LinkedListTest.java
```

Each data structure gets its own package under `com.jobhunting.dsa`
(e.g. `linkedlist`, `stack`, `queue`, `tree`, `graph`), with a matching
test package under `src/test/java`.

## Requirements

- JDK 17+
- Maven 3.9+

## Build & test

```bash
mvn test
```

Runs the full JUnit 5 suite and prints a pass/fail summary.

## Progress

### Linked List (`com.jobhunting.dsa.linkedlist`)

- [x] Constructor, `getHead`/`getTail`/`getLength`
- [x] `printList` / `printAll`
- [x] `makeEmpty`
- [x] `append`
- [ ] `prepend`
- [ ] `removeLast`

Upcoming methods (`prepend`, `removeLast`, etc.) will be added as their own
commits with matching unit tests as they're learned.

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

Personal learning/portfolio project.
