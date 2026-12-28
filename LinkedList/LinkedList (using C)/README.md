
# 🔗 Data Structures in C — Linked Lists

A structured collection of **Linked List** implementations written in **C**, covering all four fundamental variants with complete CRUD operations, dynamic memory management (`malloc`/`free`), double-pointer (`PPNODE`) manipulation, and standardized function documentation.

---

## 📂 Repository Contents

| # | Data Structure | File Name | Description |
| :-: | :--- | :--- | :--- |
| 1 | **Singly Linear Linked List** | `SinglyLLL.c` | Unidirectional linear node chain (`head` -> `NULL`) |
| 2 | **Doubly Linear Linked List** | `DoublyLLL.c` | Bidirectional linear node chain (`NULL` <-> `head` ... `tail` <-> `NULL`) |
| 3 | **Singly Circular Linked List** | `SinglyCLL.c` | Unidirectional circular chain where `last->next` points back to `first` |
| 4 | **Doubly Circular Linked List** | `DoublyCLL.c` | Bidirectional circular chain where `last->next == first` and `first->prev == last` |

---

## ⚙️ Supported Operations

Every linked list implementation includes the following 8 core functions:

* `InsertFirst()` — Inserts a new node at the beginning of the list
* `InsertLast()` — Inserts a new node at the end of the list
* `InsertAtPos()` — Inserts a new node at a specified 1-based position
* `DeleteFirst()` — Removes the first node and frees allocated memory
* `DeleteLast()` — Removes the last node and frees allocated memory
* `DeleteAtPos()` — Removes a node from a specified 1-based position
* `Display()` — Traverses and prints all elements in the list
* `Count()` — Returns the total number of nodes in the list

---

## ⏱️ Time Complexity Overview

| Operation | Singly Linear | Doubly Linear | Singly Circular | Doubly Circular |
| :--- | :---: | :---: | :---: | :---: |
| **InsertFirst** | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ |
| **InsertLast** | $O(n)$ | $O(1)$ | $O(1)$ | $O(1)$ |
| **DeleteFirst** | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ |
| **DeleteLast** | $O(n)$ | $O(n)$ | $O(n)$ | $O(1)$ |
| **InsertAtPos** | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |
| **DeleteAtPos** | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |
| **Display / Count** | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |

---

## 🚀 How to Compile & Run

Ensure you have **GCC** installed on your system.

```bash
# Compile any linked list file
gcc SinglyLLL.c -o SinglyLLL

# Run the executable (Linux / macOS)
./SinglyLLL

# Run the executable (Windows)
SinglyLLL.exe
