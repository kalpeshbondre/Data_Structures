# Linked List Implementation in C++

## Description
This project contains implementations of different types of Linked Lists using C++ and Object-Oriented Programming (OOP).

The programs use **Templates** to support generic data types and **Classes** to manage linked list operations.

## Programs

| Sr. No. | Program Name | Linked List Type |
|:---:|---|---|
| 1 | SinglyLinearLinkedList.cpp | Singly Linear Linked List |
| 2 | DoublyLinearLinkedList.cpp | Doubly Linear Linked List |
| 3 | SinglyCircularLinkedList.cpp | Singly Circular Linked List |
| 4 | DoublyCircularLinkedList.cpp | Doubly Circular Linked List |

## Diagrams

### 1. Singly Linear Linked List (SLL)

Each node contains data and a pointer to the next node. The last node points to `NULL`.

```text
first
  |
  v
+------+------+
| Data | Next | ---> +------+------+
+------+------+      | Data | Next | ---> +------+------+
                     +------+------+      | Data | NULL |
                                           +------+------+
```

### 2. Doubly Linear Linked List (DLL)

Each node contains data and two pointers: `prev` and `next`. The first node's `prev` and last node's `next` point to `NULL`.

```text
NULL <--- [Prev | Data | Next] <--> [Prev | Data | Next] <--> [Prev | Data | Next] ---> NULL
           ^
           |
         first
```

### 3. Singly Circular Linked List (SCLL)

Each node contains data and a pointer to the next node. The last node points back to the first node.

```text
          first
            |
            v
       +------+------+
       | Data | Next | ----+
       +------+------+    |
                          v
       +------+------+
  +--- | Data | Next |
  |    +------+------+
  |         |
  |         v
  |    +------+------+
  +----| Data | Next |
       +------+------+
```

### 4. Doubly Circular Linked List (DCLL)

Each node contains data and two pointers: `prev` and `next`. The last node connects to the first node, and the first node connects back to the last node.

```text
       +-------------------------------+
       |                               |
       v                               |
   [Prev | Data | Next] <--> [Prev | Data | Next] <--> [Prev | Data | Next]
       ^                                                       |
       |                                                       |
       +-------------------------------------------------------+
```

## Operations
- Insert First
- Insert Last
- Delete First
- Delete Last
- Insert At Position
- Delete At Position
- Display
- Count Nodes

## Concepts Used
- Classes and Objects
- Constructors
- Templates
- Pointers
- Dynamic Memory Allocation (`new` and `delete`)
- Doubly and Circular Linked Lists

## Compilation and Execution

Compile using g++:

```cmd
g++ 1_SinglyLinearLinkedList.cpp -o SLL
SLL.exe
```

## Author
**Kalpesh Balappa Bondre**
