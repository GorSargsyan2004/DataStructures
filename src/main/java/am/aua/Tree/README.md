# Tree Implementations & Traversals 🌲

## Public Methods (`Tree<E>` & `BinaryTree<E>`)
* `Position<E> root()`: Returns the root Position of the tree.
* `Position<E> parent(Position<E> p)`: Returns the parent of position `p`.
* `Iterable<Position<E>> children(Position<E> p)`: Returns an iterable collection of `p`'s children.
* `int numChildren(Position<E> p)`: Returns the number of children of `p`.
* `boolean isInternal(Position<E> p)`: Checks if `p` has one or more children.
* `boolean isExternal(Position<E> p)`: Checks if `p` is a leaf (zero children).
* `boolean isRoot(Position<E> p)`: Checks if `p` is the root of the tree.
* `int size()`: Returns the total number of nodes in the tree.
* `boolean isEmpty()`: Checks if the tree is empty.
* `int depth(Position<E> p)`: Returns the number of ancestors of `p`.
* `int height(Position<E> p)`: Returns the height of the subtree rooted at `p`.

### Binary Tree Specific Methods
* `Position<E> left(Position<E> p)`: Returns the left child of `p`.
* `Position<E> right(Position<E> p)`: Returns the right child of `p`.
* `Position<E> sibling(Position<E> p)`: Returns the sibling of `p`.

### Mutator Methods (`LinkedBinaryTree<E>`)
* `Position<E> addRoot(E e)`: Creates and returns the root with element `e`.
* `Position<E> addLeft(Position<E> p, E e)`: Creates left child of `p` with element `e`.
* `Position<E> addRight(Position<E> p, E e)`: Creates right child of `p` with element `e`.
* `E set(Position<E> p, E e)`: Replaces element at `p` with `e` and returns old element.
* `void attach(Position<E> p, LinkedBinaryTree<E> t1, LinkedBinaryTree<E> t2)`: Attaches trees `t1` and `t2` as left/right subtrees of leaf `p`.
* `E remove(Position<E> p)`: Removes node `p` (if it has at most one child) and promotes its child.

---

## Lecture Summaries

This package covers the concepts presented across five lectures in the AUA Data Structures curriculum:
1. **Lecture 11:** Trees (`11trees.pdf`)
2. **Lecture 12:** Binary Trees (`12binarytrees.pdf`)
3. **Lecture 13:** Tree Traversals (`13treetraversals.pdf`)
4. **Lecture 18:** Binary Search Trees (`18bst.pdf`)
5. **Lecture 19:** AVL Trees (`19avl.pdf`)

---

### 1. General Trees (Lecture 11)
A **Tree** is a non-linear abstract data type that stores elements hierarchically.
* **Terminology:**
  * **Root:** Node with no parent.
  * **Internal Node:** Node with $\ge 1$ child.
  * **External Node (Leaf):** Node with 0 children.
  * **Siblings:** Nodes that share the same parent.
  * **Ancestors / Descendants:** Nodes on the path to the root / in the subtree beneath a node.
* **Position Abstraction (`Position<E>`):** Nodes are encapsulated behind tokens providing `getElement()`, decoupling algorithms from node pointer manipulation.
* **Depth & Height:**
  * **Depth of $p$:** Number of ancestors of $p$. Calculated recursively in $O(d_p)$ time.
  * **Height of $p$:** Maximum depth among external nodes in $p$'s subtree. Calculated in $O(n_p)$ time.

---

### 2. Binary Trees (Lecture 12)
A **Binary Tree** is an ordered tree where every node has **at most two children**, designated as **left child** and **right child**.
* **Proper (Full) Binary Tree:** Every internal node has exactly two children.
  * Mathematical relation: If $i$ is internal nodes and $e$ is external nodes, then $e = i + 1$, and total nodes $n = 2e - 1 = 2i + 1$.
  * Minimum height: $h \ge \lceil \log_2(n + 1) \rceil - 1$.
  * Maximum height: $h \le (n - 1) / 2$.
* **Linked Representation (`LinkedBinaryTree`):**
  * Nodes store `element`, `parent`, `left`, `right`.
  * Update methods (`addRoot`, `addLeft`, `addRight`, `set`, `remove`) run in **$O(1)$** time.

---

### 3. Tree Traversals (Lecture 13)
Traversals visit all positions in a tree systematically:
* **Preorder Traversal:** Visit node, then recursively visit children from left to right.
  * *Order:* `Root -> Left -> Right`
  * *Applications:* Structured document printing, directory listings, prefix expression notation.
* **Inorder Traversal (Binary Trees):** Recursively visit left child, then visit node, then visit right child.
  * *Order:* `Left -> Root -> Right`
  * *Applications:* Infix arithmetic expressions, printing Binary Search Tree keys in sorted order.
* **Postorder Traversal:** Recursively visit children from left to right, then visit node.
  * *Order:* `Left -> Right -> Root`
  * *Applications:* Disk space computation (directory sizes), postfix / Reverse Polish expression evaluation.
* **Breadth-First (Level-Order) Traversal:** Visits positions level by level (depth 0, depth 1, depth 2...).
  * Implemented using a **FIFO Queue** (`am.aua.Queue.LinkedQueue`).
* **Euler Tour:** A generic perimeter walk around the tree unifying preorder, inorder, and postorder visits.

---

### 4. Binary Search Trees (Lecture 18)
A **Binary Search Tree (BST)** enforces the search-tree ordering property:
* For every node $v$ storing key $k$:
  * All keys in $v$'s **left subtree** are $< k$.
  * All keys in $v$'s **right subtree** are $> k$.
* **Inorder Traversal:** Visits keys in strictly nondecreasing order.
* **Algorithms:**
  * **`treeSearch(p, k)`:** Compares $k$ to $p$'s key and recursively recurses left ($<$) or right ($>$). Takes $O(h)$ time.
  * **Insertion:** Finds the terminal sentinel leaf where $k$ should reside and expands it into an internal node. Takes $O(h)$ time.
  * **Removal:**
    * If node has at most one child: bypass node and promote child ($O(1)$ after locating).
    * If node has two children: swap with its **inorder predecessor** (maximum of left subtree) or **inorder successor** (minimum of right subtree), which is guaranteed to have at most one child, and remove that node. Takes $O(h)$ time.
* **The Degeneration Problem:** If keys are inserted in sorted or near-sorted order, the tree degenerates into a linear linked list of height $h = O(n)$, causing all operations to take $O(n)$ worst-case time.

---

### 5. AVL Trees (Lecture 19)
An **AVL Tree** (Adelson-Velsky and Landis, 1962) is a self-balancing binary search tree that prevents degeneration.
* **Height-Balance Property:** For every internal node $p$, the heights of its children differ by at most 1:
  $$\left|\text{height}(\text{left}(p)) - \text{height}(\text{right}(p))\right| \le 1$$
* **Logarithmic Height Guarantee:** An AVL tree storing $n$ entries has height:
  $$h \le 2 \log_2(n) + 2 = O(\log n)$$
* **Trinode Restructuring (Rotations):**
  * When an insertion or deletion causes an imbalance at node $z$, identify taller child $y$ and taller grandchild $x$.
  * Restructure $x, y, z$ via rotations:
    * **Single Rotation:** Left-Left or Right-Right alignment ($O(1)$).
    * **Double Rotation:** Left-Right or Right-Left alignment ($O(1)$).
* **AVL Insertion:** Standard BST insertion followed by `rebalance(p)` walking up the ancestor path. **At most one trinode restructuring** is required to restore global balance. ($O(\log n)$ total).
* **AVL Removal:** Standard BST removal followed by `rebalance(p)`. Imbalance can propagate upward, requiring up to **$O(\log n)$ trinode restructurings**. ($O(\log n)$ total).

---

## Complexity Summary

| Operation | `LinkedBinaryTree` | Binary Search Tree (Unbalanced) | `AVLTree` / `AVLMap` |
| :--- | :--- | :--- | :--- |
| `size()`, `isEmpty()` | $O(1)$ | $O(1)$ | $O(1)$ |
| `depth(p)` | $O(d_p)$ | $O(d_p)$ | $O(d_p) \le O(\log n)$ |
| `height()` | $O(n)$ | $O(h)$ | $O(\log n)$ |
| `addRoot`, `addLeft`, `addRight` | $O(1)$ | N/A | N/A |
| `search` / `get(k)` | N/A | $O(h)$ (worst: $O(n)$) | **$O(\log n)$** |
| `insert` / `put(k, v)` | N/A | $O(h)$ (worst: $O(n)$) | **$O(\log n)$** |
| `remove` / `remove(k)` | $O(1)$ | $O(h)$ (worst: $O(n)$) | **$O(\log n)$** |
| Traversals (`preorder`, `inorder`, `postorder`, `breadthfirst`) | $O(n)$ | $O(n)$ | $O(n)$ |

---

## Demonstration
Run `Main.java` in this package to see live examples:
```bash
java -cp target/classes am.aua.Tree.Main
```
Demonstrates arithmetic expression tree construction, node property checks, all 4 traversal algorithms (preorder, inorder, postorder, breadth-first), and node mutations.
