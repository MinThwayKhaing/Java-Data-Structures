# The Constructor — Building the First Node

This explains `Constructor.java` in both `linkedlist/` and `doublylinkedlist/`.
No jargon, just what's actually happening.

## Think of it like a train

A linked list is a line of train cars. Each car is called a **Node**. A car
doesn't know about the whole train — it only knows the car right after it
(and, in a doubly linked list, the car right before it too).

![Singly linked list: head points at 11, which chains forward through 3 and 23 to 7, which points to null; tail points at 7](images/linkedlist-diagram.svg)

> This picture shows a list with four nodes already linked together — that's
> what you get *after* `append` has run a few times (coming in a later file).
> `Constructor.java` on its own only ever builds the one-node case below,
> where `head` and `tail` point at the same node.

```java
class Node {
    int value;
    Node next;   // the car after this one
    Node prev;   // (doubly linked list only) the car before this one
}
```

- `value` — what this car is carrying.
- `next` — a pointer to the next car. If there's no car after it, this is `null`.
- `prev` — only exists in the doubly linked list. Points to the car before it.

## What happens when you write `new Constructor(4)`?

```java
public Constructor(int value) {
    Node newNode = new Node(value);
    head = newNode;
    tail = newNode;
    length = 1;
}
```

Picture it step by step:

1. **`Node newNode = new Node(value)`** — you build one train car and put `4`
   inside it. It's not connected to anything yet.
2. **`head = newNode`** — `head` is just a label that says "this is where the
   train starts." Right now the train has one car, so that one car is the start.
3. **`tail = newNode`** — `tail` says "this is where the train ends." Same
   car — with only one car, it's both the front and the back at once.
4. **`length = 1`** — we keep a running count so we never have to walk the
   whole train just to know how many cars there are.

That's it. A brand-new list is just one car that happens to be both the
head and the tail.

## Singly vs. doubly — what actually changes?

![Doubly linked list: the same four nodes 11, 3, 23, 7, but now with a second row of arrows running backward from 7 through 23 and 3 to 11, plus null on both outer ends](images/doublylinkedlist-diagram.svg)

The only real difference right now is the `Node` class:

| | `linkedlist.Constructor` | `doublylinkedlist.Constructor` |
|---|---|---|
| Can go forward (`next`) | ✅ | ✅ |
| Can go backward (`prev`) | ❌ | ✅ |

A singly linked list is a one-way street — you can only walk forward from
`head` toward `tail`. A doubly linked list is a two-way street — from any
car, you can also walk backward. That backward pointer (`prev`) is what
will make operations like `removeLast()` much easier later, since you won't
need to walk the whole list just to find the second-to-last car.

## Why bother with `getHead()` / `getTail()` / `getLength()`?

`head`, `tail`, and `length` are marked `private` — code outside the class
can't touch them directly. The getters are the only approved window into
the list's state, which is also how the tests check that the constructor
did its job correctly.

## What's next

This file intentionally does *only* construction — no `append`, no
`remove`, nothing that changes the list after it's built. Those come next,
each as its own file (`Append.java`, `RemoveLast.java`, …), the same way
you'd learn them one at a time in a course.
