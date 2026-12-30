# Queue Implementation

## Description

This project contains implementations of Queue using **Singly Linked List** in three programming languages: C, C++, and Java.

A Queue is a linear data structure that follows the **FIFO (First In, First Out)** principle. Insertion is performed at the **REAR**, and deletion is performed from the **FRONT**.

## Programs

| Sr. No. | Program Name | Programming Language |
|:---:|---|---|
| 1 | Queue.c | C |
| 2 | GenericQueue.cpp | C++ |
| 3 | Queue.java | Java |

## Diagram

The following diagrams illustrate the memory representation and pointer connections of a Queue using a Singly Linked List.

### 1. Queue Representation

Each node contains two parts: `data` and `next`. The `first` pointer points to the FRONT of the Queue. The REAR represents the last node.

```text
       FRONT                                      REAR
         |                                          |
         ▼                                          ▼
       first
         |
         ▼
   100       200       300
┌──────┬──────┐    ┌──────┬──────┐    ┌──────┬──────┐
│
