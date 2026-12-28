
# Linked List Implementations

## Description

This project contains implementations of four different types of Linked Lists using three programming languages: **C, C++, and Java**.

The purpose of this project is to understand Linked List data structures, memory management, pointers, references, and Object-Oriented Programming concepts through practical implementations.

## Programming Languages

| Sr. No. | Programming Language | Implementation |
|:---:|---|---|
| 1 | C | [LinkedList (using C)](./LinkedList%20%28using%20C%29/) |
| 2 | C++ | [LinkedList (using C++)](./LinkedList%20%28using%20C%2B%2B%29/) |
| 3 | Java | [LinkedList (using Java)](./LinkedList%20%28using%20Java%29/) |

## Types of Linked Lists

The following four types of Linked Lists are implemented in each programming language:

1. Singly Linear Linked List (SLL)
2. Doubly Linear Linked List (DLL)
3. Singly Circular Linked List (SCLL)
4. Doubly Circular Linked List (DCLL)

## Diagrams

The following diagrams illustrate the memory representation and pointer connections of each Linked List.

### 1. Singly Linear Linked List (SLL)

Each node contains two parts: `data` and `next`. The last node points to `NULL`.

```text
       head
     ┌───────┐
     │  100  │
     └───┬───┘
         │
         ▼
         100                       200                       300
     ┌──────┬──────┐           ┌──────┬──────┐           ┌──────┬──────┐
     │  11  │ 200  │ ────────► │  21  │ 300  │ ────────► │  51  │ NULL │
     └──────┴──────┘           └──────┴──────┘           └──────┴──────┘
       data   next               data   next               data   next
```

### 2. Doubly Linear Linked List (DLL)

Each node contains three parts: `prev`, `data`, and `next`. The first node's previous pointer and last node's next pointer point to `NULL`.

```text
             head                                                    tail
           ┌───────┐                                               ┌───────┐
           │  100  │                                               │  300  │
           └───┬───┘                                               └───┬───┘
               │                                                       │
               ▼                                                       ▼
       100                         200                         300
  NULL  ┌──────┬──────┬──────┐    ┌──────┬──────┬──────┐    ┌──────┬──────┬──────┐  NULL
   ◄─── │ NULL │  11  │ 200  │ ◄─►│ 100  │  21  │ 300  │ ◄─►│ 200  │  51  │ NULL │ ───►
        └──────┴──────┴──────┘    └──────┴──────┴──────┘    └──────┴──────┴──────┘
          prev   data   next        prev   data   next        prev   data   next
```

### 3. Singly Circular Linked List (SCLL)

Each node contains two parts: `data` and `next`. The last node's next pointer stores the address of the first node instead of `NULL`.

```text
       head                                                tail
     ┌───────┐                                           ┌───────┐
     │  100  │                                           │  300  │
     └───┬───┘                                           └───┬───┘
         │                                                   │
         ▼                                                   ▼
         100                       200                       300
     ┌──────┬──────┐           ┌──────┬──────┐           ┌──────┬──────┐
     │  11  │ 200  │ ────────► │  21  │ 300  │ ────────► │  51  │ 100  │
     └──────┴──────┘           └──────┴──────┘           └──────┴──────┘
       data   next               data   next               data   next
         ▲                                                   │
         └───────────────────────────────────────────────────┘
```

### 4. Doubly Circular Linked List (DCLL)

Each node contains three parts: `prev`, `data`, and `next`. The last node connects to the first node, and the first node connects back to the last node.

```text
             head                                                    tail
           ┌───────┐                                               ┌───────┐
           │  100  │                                               │  300  │
           └───┬───┘                                               └───┬───┘
               │                                                       │
               ▼                                                       ▼
       100                         200                         300
       ┌──────┬──────┬──────┐    ┌──────┬──────┬──────┐    ┌──────┬──────┬──────┐
   ┌── │ 300  │  11  │ 200  │ ◄─►│ 100  │  21  │ 300  │ ◄─►│ 200  │  51  │ 100  │ ──┐
   │   └──────┴──────┴──────┘    └──────┴──────┴──────┘    └──────┴──────┴──────┘    │
   │     prev   data   next        prev   data   next        prev   data   next      │
   │                                                                                 │
   └─────────────────────────────────────────────────────────────────────────────────┘
```

*Note: The addresses and data values shown in these diagrams are illustrative examples.*

## Operations

Each Linked List implementation supports the following operations:

- Insert First
- Insert Last
- Delete First
- Delete Last
- Insert At Position
- Delete At Position
- Display
- Count Nodes

## Concepts Covered

- Data Structures
- Dynamic Memory Allocation
- Pointers and References
- Structures and Classes
- Constructors
- Templates and Generics
- Memory Management
- Linear and Circular Linked Lists
- Doubly and Singly Linked Lists

## Author

**Kalpesh Balappa Bondre**
