# Linked List Implementation Using Java

## 1. Description

This folder contains implementations of four types of Linked Lists using **Java** and **Generics**.

A Linked List is a linear data structure in which elements are stored in individual nodes. Each node contains data and references to other nodes.

Java Generics allow the same Linked List implementation to work with different data types, such as `Integer`, `Float`, `Double`, and `String`.

### Types of Linked Lists

1. **Singly Linear Linked List (SLL)** – Each node contains data and a reference to the next node.
2. **Doubly Linear Linked List (DLL)** – Each node contains data and references to both the next and previous nodes.
3. **Singly Circular Linked List (SCLL)** – The last node points back to the first node.
4. **Doubly Circular Linked List (DCLL)** – Each node contains next and previous references, forming a circular connection in both directions.

---

## 2. Programs

| Sr. No. | Program Name | Description |
|:---:|---|---|
| 1 | `1_SinglyLinearLinkedList.java` | Implementation of Singly Linear Linked List |
| 2 | `2_DoublyLinearLinkedList.java` | Implementation of Doubly Linear Linked List |
| 3 | `3_SinglyCircularLinkedList.java` | Implementation of Singly Circular Linked List |
| 4 | `4_DoublyCircularLinkedList.java` | Implementation of Doubly Circular Linked List |

---

## 3. Diagrams

The following diagrams represent the internal structure of each Linked List.

*Note: Memory addresses (100, 200, 300) and data values (11, 21, 51) are illustrative examples used only for understanding.*

### 1. Singly Linear Linked List (SLL)

Each node contains two parts:
- **Data:** Stores the actual value.
- **Next:** Stores the reference to the next node.

The last node points to `null`.

```text
       first
     ┌───────┐
     │  100  │
     └───┬───┘
         │
         ▼
    100                    200                    300
  ┌──────┬──────┐       ┌──────┬──────┐       ┌──────┬──────┐
  │  11  │ 200  │ ────► │  21  │ 300  │ ────► │  51  │ null │
  └──────┴──────┘       └──────┴──────┘       └──────┴──────┘
    data   next           data   next           data   next
```

### 2. Doubly Linear Linked List (DLL)

Each node contains three parts:
- **Prev:** Reference to the previous node.
- **Data:** Stores the actual value.
- **Next:** Reference to the next node.

The first node's previous reference and the last node's next reference are `null`.

```text
       first                                             last
     ┌───────┐                                         ┌───────┐
     │  100  │                                         │  300  │
     └───┬───┘                                         └───┬───┘
         │                                                 │
         ▼                                                 ▼
   100                   200                   300
  ┌──────┬──────┬──────┐  ┌──────┬──────┬──────┐  ┌──────┬──────┬──────┐
  │ null │  11  │ 200  │◄►│ 100  │  21  │ 300  │◄►│ 200  │  51  │ null │
  └──────┴──────┴──────┘  └──────┴──────┴──────┘  └──────┴──────┴──────┘
    prev   data   next      prev   data   next      prev   data   next
```

### 3. Singly Circular Linked List (SCLL)

Each node contains two parts:
- **Data:** Stores the actual value.
- **Next:** Stores the reference to the next node.

The last node points back to the first node instead of `null`.

```text
       first
     ┌───────┐
     │  100  │
     └───┬───┘
         │
         ▼
    100                    200                    300
  ┌──────┬──────┐       ┌──────┬──────┐       ┌──────┬──────┐
  │  11  │ 200  │ ────► │  21  │ 300  │ ────► │  51  │ 100  │
  └──────┴──────┘       └──────┴──────┘       └──────┴───┬──┘
    data   next           data   next           data   next
       ▲                                               │
       └───────────────────────────────────────────────┘
```

### 4. Doubly Circular Linked List (DCLL)

Each node contains three parts:
- **Prev:** Reference to the previous node.
- **Data:** Stores the actual value.
- **Next:** Reference to the next node.

The last node points to the first node, and the first node's previous reference points to the last node.

```text
       first                                             last
     ┌───────┐                                         ┌───────┐
     │  100  │                                         │  300  │
     └───┬───┘                                         └───┬───┘
         │                                                 │
         ▼                                                 ▼
   100                   200                   300
  ┌──────┬──────┬──────┐  ┌──────┬──────┬──────┐  ┌──────┬──────┬──────┐
  │ 300  │  11  │ 200  │◄►│ 100  │  21  │ 300  │◄►│ 200  │  51  │ 100  │
  └───┬──┴──────┴──────┘  └──────┴──────┴──────┘  └──────┴──────┴──┬───┘
      ▲                                                            │
      └────────────────────────────────────────────────────────────┘
       prev   data   next      prev   data   next      prev   data   next
```

---

## 4. Operations

All four Linked List implementations support the following operations:

| Operation | Description |
|---|---|
| `InsertFirst()` | Inserts a new node at the beginning. |
| `InsertLast()` | Inserts a new node at the end. |
| `InsertAtPos()` | Inserts a new node at a specified position. |
| `DeleteFirst()` | Deletes the first node. |
| `DeleteLast()` | Deletes the last node. |
| `DeleteAtPos()` | Deletes a node from a specified position. |
| `Display()` | Displays all elements of the Linked List. |
| `Count()` | Returns the total number of nodes. |

---

## 5. Concepts Used

The following Java concepts are used in these implementations:

- **Classes and Objects:** Used to represent nodes and Linked List objects.
- **Constructors:** Used to initialize node and Linked List objects.
- **Generics (`<T>`):** Allow Linked Lists to store different data types.
- **References:** Used to connect nodes with each other.
- **Dynamic Memory Allocation (`new`):** Used to create nodes dynamically.
- **Garbage Collection:** Java automatically manages unused objects.
- **Access Modifiers:** `public` is used to control member accessibility.
- **Loops:** Used for traversing and manipulating nodes.
- **Conditional Statements:** Used to handle different Linked List conditions.
- **Encapsulation:** Data and related operations are grouped inside classes.

---

## 6. Compilation and Execution

Java programs are compiled using the `javac` compiler and executed using the `java` command.

### 1. Singly Linear Linked List

```cmd
java 1_SinglyLinearLinkedList.java
```

### 2. Doubly Linear Linked List

```cmd
java 2_DoublyLinearLinkedList.java
```

### 3. Singly Circular Linked List

```cmd
java 3_SinglyCircularLinkedList.java
```

### 4. Doubly Circular Linked List

```cmd
java 4_DoublyCircularLinkedList.java
```

## Author

** Kalpesh Balappa Bondre** 
