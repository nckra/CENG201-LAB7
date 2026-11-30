# CENG 201 – LAB 7 Questions and Complexity
**Student:** Sudenaz Çakır  
**Student ID:** 230446030

## Exercise 1 – Questions

### 1. What would happen if `queue2.enqueue(value)` were placed before the recursive call?
The values would be enqueued while recursion goes deeper, so Queue 2 would contain `10 -> 20 -> 30 -> 40 -> 50`. The order would remain unchanged. Enqueuing after the recursive call is what reverses the order during recursion unwinding.

### 2. What is the time complexity?
Each of the n elements is dequeued once and enqueued once. Both operations take O(1) with front and rear references, so the total time complexity is **O(n)**. The recursion call stack uses O(n) auxiliary space, and Queue 2 stores O(n) elements.

## Exercise 2 – Part D: Time Complexity Table

| Data structure / Algorithm | Operation | Best Case | Worst Case |
|---|---|---:|---:|
| Queue (singly linked list with rear) | Enqueue | O(1) | O(1) |
| Queue (singly linked list with front) | Dequeue | O(1) | O(1) |
| Doubly Linked List (with tail) | Insert at end | O(1) | O(1) |
| Doubly Linked List | Search by ID | O(1) | O(n) |
| Doubly Linked List | Delete by ID | O(1) | O(n) |
| Selection Sort | Sorting | O(n²) | O(n²) |
| Insertion Sort | Sorting | O(n) | O(n²) |

### Why do the sorting algorithms have different complexities?

**Selection Sort:** O(n²) in all cases because it scans the remaining unsorted portion to find the minimum on every pass, even if the input is already sorted.

**Insertion Sort:**
- Best case: O(n), when records are already sorted. Each item is checked once and no shifting is needed.
- Worst case: O(n²), when records are in reverse order. Each new item may need to move across the sorted portion.

## Implementation notes
- Exercise 1 uses two custom singly linked-list queues and recursion.
- Exercise 2 uses a FIFO singly linked queue and a doubly linked list with head and tail references.
- Student records support insert, search, grade update, delete, forward display, and backward display.
- Both iterative sorting algorithms are implemented in ascending grade order.
- Separate copies of the same unsorted records are used to test Selection Sort and Insertion Sort independently.
