# Map & Sorted Map Implementations 📚

## Public Methods (`Map<K, V>`)
* `int size()`: Returns the number of entries in the map.
* `boolean isEmpty()`: Checks whether the map is empty.
* `V get(K key)`: Returns the value associated with `key`, or `null` if not found.
* `V put(K key, V value)`: Associates `value` with `key`. Returns the previous value, or `null`.
* `V remove(K key)`: Removes and returns the value associated with `key`, or `null`.
* `Iterable<K> keySet()`: Returns an iterable collection of all keys.
* `Iterable<V> values()`: Returns an iterable collection of all values.
* `Iterable<Entry<K, V>> entrySet()`: Returns an iterable collection of all key-value entries.

## Additional Methods (`SortedMap<K, V>`)
* `Entry<K, V> firstEntry()`: Returns entry with minimal key.
* `Entry<K, V> lastEntry()`: Returns entry with maximal key.
* `Entry<K, V> ceilingEntry(K key)`: Returns entry with least key $\ge key$.
* `Entry<K, V> floorEntry(K key)`: Returns entry with greatest key $\le key$.
* `Entry<K, V> lowerEntry(K key)`: Returns entry with greatest key $< key$.
* `Entry<K, V> higherEntry(K key)`: Returns entry with least key $> key$.
* `Iterable<Entry<K, V>> subMap(K fromKey, K toKey)`: Returns all entries with keys in range $[fromKey, toKey)$.

---

## Lecture Summary: Maps (Lecture 17)

This package covers the concepts presented in **Lecture 17: Maps** (`17maps.pdf`) of the AUA Data Structures course, supplemented by balanced tree map structures.

---

### 1. Map ADT Concepts
A **Map** (also known as an *associative store*, *dictionary*, or *symbol table*) stores key-value pairs where **keys are strictly unique**:
* **Versus Arrays:** In an array, indices are integers $0 \le i < n$. In a map, keys can be arbitrary objects (e.g., student IDs, words, dates).
* **Versus Priority Queues:** A priority queue only accesses the element with minimum key (`min()`, `removeMin()`). A map allows direct associative access to *any* element via its key (`get(k)`).
* **Null Handling:** `get(k)` returns `null` if the key is not found; `put(k, v)` returns the previous value replaced by the new association.

---

### 2. Architecture & Design Patterns
* **`Entry<K, V>`:** An interface defining `getKey()` and `getValue()`.
* **`AbstractMap<K, V>`:** Provides a skeletal implementation of `isEmpty()`, a concrete nested `MapEntry<K, V>` class, and adapter iterators for `keySet()` and `values()` built on top of `entrySet()`.
* **`AbstractSortedMap<K, V>`:** Extends `AbstractMap` to support keys with a total order relation, managing a `Comparator<K>` (or natural order via `DefaultComparator`) and providing auxiliary comparison and key validation methods.

---

### 3. Implementations in This Package

#### A. Unsorted Search Table (`UnsortedTableMap`)
* **Underlying Structure:** An unsorted `ArrayList` of `MapEntry<K, V>`.
* **Mechanism:** Searches are performed by sequentially scanning through the list from beginning to end.
* **Performance:**
  * `get(k)`: $O(n)$ worst-case.
  * `put(k, v)`: $O(n)$ worst-case (must scan to ensure uniqueness before inserting).
  * `remove(k)`: $O(n)$ worst-case (scans and shifts elements).
* **Use Case:** Small datasets or situations where insertions occur without lookups.

#### B. Sorted Search Table (`SortedTableMap`)
* **Underlying Structure:** An `ArrayList` maintained in strictly nondecreasing order of keys.
* **Mechanism:** Uses **Binary Search** (`findIndex` / `findPosition`) in $O(\log n)$ time.
  * Returns the exact index if key exists, or the index of the first entry with a larger key.
* **Performance:**
  * `get(k)`: **$O(\log n)$** via binary search.
  * `firstEntry()`, `lastEntry()`: **$O(1)$** index lookup.
  * `ceilingEntry(k)`, `floorEntry(k)`, `lowerEntry(k)`, `higherEntry(k)`: **$O(\log n)$** using binary search index boundaries.
  * `put(k, v)`: **$O(n)$** because inserting into the middle of an array requires shifting elements.
  * `remove(k)`: **$O(n)$** because removing an entry requires shifting elements leftward.
  * `subMap(fromKey, toKey)`: **$O(s + \log n)$** where $s$ is the size of the returned range.
* **Use Case:** Static or rarely-updated lookup tables (e.g., dictionary lookup, tax brackets).

#### C. Self-Balancing AVL Map (`AVLMap`)
* **Underlying Structure:** An AVL tree (`AVLTree<K, V>`) storing entries at internal positions with sentinel leaves.
* **Mechanism:** Combines binary search tree ordering with height-balanced rotations (single and double rotations / trinode restructurings).
* **Performance:**
  * `get(k)`: **$O(\log n)$**
  * `put(k, v)`: **$O(\log n)$** (insertion + at most 1 restructuring)
  * `remove(k)`: **$O(\log n)$** (removal + at most $O(\log n)$ restructurings)
  * All sorted map operations (`ceiling`, `floor`, etc.): **$O(\log n)$**
* **Use Case:** Highly dynamic workloads requiring fast searches *and* frequent insertions/deletions.

---

## Performance Summary

| Operation | `UnsortedTableMap` | `SortedTableMap` | `AVLMap` |
| :--- | :--- | :--- | :--- |
| `size()`, `isEmpty()` | $O(1)$ | $O(1)$ | $O(1)$ |
| `get(k)` | $O(n)$ | $O(\log n)$ | $O(\log n)$ |
| `put(k, v)` | $O(n)$ | $O(n)$ | $O(\log n)$ |
| `remove(k)` | $O(n)$ | $O(n)$ | $O(\log n)$ |
| `firstEntry()`, `lastEntry()` | $O(n)$ | $O(1)$ | $O(\log n)$ |
| `ceilingEntry()`, `floorEntry()` | $O(n)$ | $O(\log n)$ | $O(\log n)$ |
| `subMap(fromKey, toKey)` | $O(n)$ | $O(s + \log n)$ | $O(s + \log n)$ |

---

## Demonstration
Run `Main.java` in this package to see live examples:
```bash
java -cp target/classes am.aua.Map.Main
```
Demonstrates basic Map operations, SortedTableMap boundary queries (`floor`, `ceiling`, `subMap`), and AVLMap self-balancing properties.
