# Java Data Structures & Algorithms

Java implementations of core data structures and algorithms, each backed
by unit tests. A personal project for learning DSA.

## Project structure

```
.
├── pom.xml
├── README.md
└── src
    ├── main/java/com/dsa/
    │   ├── linkedlist/
    │   │   └── LinkedList.java
    │   └── doublylinkedlist/
    │       └── DoublyLinkedList.java
    └── test/java/com/dsa/
        ├── linkedlist/
        │   └── LinkedListTest.java
        └── doublylinkedlist/
            └── DoublyLinkedListTest.java
```

Each data structure gets its own package under `com.dsa`
(e.g. `linkedlist`, `doublylinkedlist`, `stack`, `queue`, `tree`, `graph`),
with a matching test package under `src/test/java`.

## Requirements

- JDK 17+
- Maven 3.9+

## Build & test

```bash
mvn test
```

Runs the full JUnit 5 suite and prints a pass/fail summary.

## Progress

### Linked List (`com.dsa.linkedlist`)

- [x] Constructor, `getHead`/`getTail`/`getLength`
- [x] `printList` / `printAll`
- [x] `makeEmpty`
- [x] `append`
- [ ] `prepend`
- [ ] `removeLast`

Upcoming methods (`prepend`, `removeLast`, etc.) will be added as their own
commits with matching unit tests as they're learned.

### Doubly Linked List (`com.dsa.doublylinkedlist`)

- [x] Constructor, `getHead`/`getTail`/`getLength`
- [x] `printList` / `printAll`
- [ ] `append`
- [ ] `prepend`
- [ ] `removeLast`
- [ ] `removeFirst`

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
