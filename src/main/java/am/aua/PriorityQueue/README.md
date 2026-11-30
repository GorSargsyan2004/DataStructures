# Priority Queue & Heap Implementations 📚

## Public Methods (`PriorityQueue<K, V>`)
* `int size()`: Returns the number of entries in the priority queue.
* `boolean isEmpty()`: Checks whether the priority queue is empty.
* `Entry<K, V> insert(K key, V value)`: Inserts a key-value entry and returns it.
* `Entry<K, V> min()`: Returns (without removing) an entry with minimal key.
* `Entry<K, V> removeMin()`: Removes and returns an entry with minimal key.

---

## Lecture Summaries

This package covers the concepts presented in the AUA Data Structures course across three lectures:
1. **Lecture 14:** Priority Queues (`14priorityqueues.pdf`)
2. **Lecture 15:** Heaps (`15heaps.pdf`)
3. **Lecture 16:** Priority Queue Sorting (`16pqsorting.pdf`)

---

### 1. Priority Queue ADT (Lecture 14)
A **Priority Queue** is an abstract data type that stores a collection of prioritized elements called **entries** (key-value pairs, `Entry<K, V>`).
* **Keys as Priorities:** Keys define the priority according to a total order relation:
  * **Reflexivity:** $k \le k$
  * **Antisymmetry:** If $k_1 \le k_2$ and $k_2 \le k_1$, then $k_1 = k_2$
  * **Transitivity:** If $k_1 \le k_2$ and $k_2 \le k_3$, then $k_1 \le k_3$
* **Min-Priority Queue:** The element with the **smallest key** is given top priority and is the first to be removed.
* **Ordering Schemes:**
  * **Natural Ordering (`Comparable`):** Keys implement `compareTo`. Handled through `DefaultComparator`.
  * **Custom Ordering (`Comparator`):** External comparator passed to the priority queue constructor (e.g., to create a Max-Priority Queue).
* **Entry Composition Pattern:** Rather than storing bare elements, entries wrap `(key, value)`.

#### Basic Implementations using Positional Lists
* **`UnsortedPriorityQueue`:** Entries appended to an unsorted list.
  * `insert`: $O(1)$ by adding to the end.
  * `min()` / `removeMin()`: $O(n)$ requires scanning the entire list to locate the minimum.
* **`SortedPriorityQueue`:** Entries kept in nondecreasing sorted order.
  * `insert`: $O(n)$ requires scanning from the back to find the correct insertion position.
  * `min()` / `removeMin()`: $O(1)$ directly accesses the first element.

---

### 2. Heaps (Lecture 15)
A **Heap** provides an optimal compromise between sorted and unsorted lists, achieving logarithmic $O(\log n)$ bounds for both insertions and deletions.

#### Heap Properties
1. **Heap-Order Property (Min-Heap):** For every position $p$ other than the root, $\text{key}(p) \ge \text{key}(\text{parent}(p))$. Consequently, the minimum key is always stored at the root.
2. **Complete Binary Tree Property:** A tree with height $h$ is complete if all levels $0, 1, \dots, h-1$ have the maximum number of nodes, and level $h$ is filled strictly from left to right.
   * A complete binary tree storing $n$ elements has height $h = \lfloor \log_2 n \rfloor$.

#### Array-Based Heap Representation
Complete binary trees can be efficiently represented using a contiguous dynamic array (`ArrayList`) without explicit tree nodes or pointers:
* Root is stored at index `0`.
* For a node at index `j`:
  * **Parent:** $\lfloor(j - 1) / 2\rfloor$
  * **Left Child:** $2j + 1$
  * **Right Child:** $2j + 2$

#### Core Heap Algorithms
* **Up-Heap Bubbling (`upHeap`):**
  * When inserting an entry, append it to the end of the array (preserving completeness).
  * Swap upward with its parent as long as its key is smaller than its parent's key.
  * Runs in $O(\log n)$ time (at most $h$ swaps).
* **Down-Heap Bubbling (`downHeap`):**
  * When removing the minimum (`removeMin`), replace the root with the last element of the heap and discard the last position.
  * Swap downward with the **smaller** of its children until the heap-order property is restored.
  * Runs in $O(\log n)$ time.
* **Bottom-Up Heap Construction (`heapify`):**
  * Given $n$ initial entries, start from the parent of the last entry ($\lfloor(n - 1) / 2\rfloor$) down to index 0, calling `downHeap(j)`.
  * **Time Complexity:** Runs in strictly **$O(n)$** linear time because the sum $\sum_{i=1}^{h} \frac{i}{2^i} \le 2$, meaning most nodes are near the bottom of the tree with very small heights.

---

### 3. Priority Queue Sorting (Lecture 16)
Any priority queue can be used to sort a sequence $S$ of $n$ elements in a two-phase framework:
1. **Phase 1:** Insert all elements of $S$ into priority queue $P$.
2. **Phase 2:** Repeatedly invoke `P.removeMin()` to extract elements in sorted order back into $S$.

| PQ Implementation | Phase 1 (Insert $n$ items) | Phase 2 (Extract $n$ items) | Total Sorting Time | Equivalent Algorithm |
| :--- | :--- | :--- | :--- | :--- |
| **Unsorted List** | $O(n)$ | $O(n^2)$ | $O(n^2)$ | **Selection Sort** |
| **Sorted List** | $O(n^2)$ | $O(n)$ | $O(n^2)$ | **Insertion Sort** |
| **Heap (Standard)** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | **Heap Sort** |
| **Heap (Bottom-Up)**| $O(n)$ | $O(n \log n)$ | $O(n \log n)$ | **Optimized Heap Sort** |

* **In-Place Heap Sort:** Uses a Max-Heap within the original array to sort in nondecreasing order without auxiliary memory overhead ($O(1)$ extra space).

---

## Performance Summary

| Operation | `UnsortedPriorityQueue` | `SortedPriorityQueue` | `HeapPriorityQueue` |
| :--- | :--- | :--- | :--- |
| `size()`, `isEmpty()` | $O(1)$ | $O(1)$ | $O(1)$ |
| `min()` | $O(n)$ | $O(1)$ | $O(1)$ |
| `insert(k, v)` | $O(1)$ | $O(n)$ | $O(\log n)$ |
| `removeMin()` | $O(n)$ | $O(1)$ | $O(\log n)$ |
| `heapify()` (Construction) | N/A | N/A | $O(n)$ |

---

## Demonstration
Run `Main.java` in this package to see live examples:
```bash
java -cp target/classes am.aua.PriorityQueue.Main
```
Demonstrates min-heap operations, bottom-up $O(n)$ heapify, unsorted/sorted comparisons, and custom comparator max-priority queues.
