# Linked List Implementation in C (Using Structures and Pointers)

## 📌 Overview

This repository contains implementations of all four types of Linked Lists in C using **Structures, Pointers, and Dynamic Memory Allocation**.

Linked Lists are dynamic data structures in which elements (nodes) are connected using pointers.

## 📂 Programs

| Sr. No. | Program Name | Linked List Type |
|:---:|---|---|
| 1 | `1_SinglyLinearLinkedList.c` | Singly Linear Linked List (SLL) |
| 2 | `2_DoublyLinearLinkedList.c` | Doubly Linear Linked List (DLL) |
| 3 | `3_SinglyCircularLinkedList.c` | Singly Circular Linked List (SCLL) |
| 4 | `4_DoublyCircularLinkedList.c` | Doubly Circular Linked List (DCLL) |

## 📖 Operations Implemented

Each linked list implementation provides the following operations:

| Sr. No. | Function Name | Description |
|:---:|---|---|
| 1 | `InsertFirst()` | Inserts a node at the beginning. |
| 2 | `InsertLast()` | Inserts a node at the end. |
| 3 | `DeleteFirst()` | Deletes the first node. |
| 4 | `DeleteLast()` | Deletes the last node. |
| 5 | `Display()` | Displays all elements. |
| 6 | `Count()` | Returns the total number of nodes. |
| 7 | `InsertAtPos()` | Inserts a node at a specified position. |
| 8 | `DeleteAtPos()` | Deletes a node from a specified position. |

## 🧠 Concepts Used

- C Programming
- Structures (`struct`)
- Pointers
- Pointer to Structure
- Dynamic Memory Allocation (`malloc()`)
- Dynamic Memory Deallocation (`free()`)
- Call by Value
- Call by Address
- Pointer Manipulation
- Linked List Data Structures
- Functions
- Conditional Statements
- Loops

## 🔍 Linked List Structures

### 1. Singly Linear Linked List (SLL)

- Each node contains data and a pointer to the next node.
- The last node points to `NULL`.

`NULL → [Data|Next] → [Data|Next] → NULL`

### 2. Doubly Linear Linked List (DLL)

- Each node contains data, a next pointer, and a previous pointer.
- The first node's previous pointer and last node's next pointer point to `NULL`.

`NULL ⇄ [Prev|Data|Next] ⇄ [Prev|Data|Next] ⇄ NULL`

### 3. Singly Circular Linked List (SCLL)

- Each node contains data and a pointer to the next node.
- The last node points back to the first node.

`First → [Data|Next] → [Data|Next] ─┐`

`  ↑_______________________________|`

### 4. Doubly Circular Linked List (DCLL)

- Each node contains data, a next pointer, and a previous pointer.
- The last node's next pointer points to the first node.
- The first node's previous pointer points to the last node.

`First ⇄ [Data] ⇄ [Data] ⇄ Last`

`  ↑________________________↓`

## ⚙️ How to Compile and Run

Using GCC compiler:

**Compile:**

```bash
gcc 1_SinglyLinearLinkedList.c -o SLL
```

**Run (Windows CMD):**

```cmd
SLL.exe
```

Similarly, compile and execute the remaining programs by changing the filename and executable name.

## 🎯 Learning Objectives

- Understand the working of different types of Linked Lists.
- Learn how to create and manage nodes using structures.
- Understand dynamic memory allocation and deallocation.
- Learn pointer manipulation.
- Implement insertion and deletion operations.
- Understand the differences between linear and circular linked lists.
- Develop problem-solving and logical thinking skills.

## 👨‍💻 Author

**Kalpesh Balappa Bondre**

**Language:** C

**Topic:** Data Structures – Linked List

---

*Practice makes programming better!*
