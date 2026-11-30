package am.aua.Tree;

import am.aua.PositionalList.Position;

/**
 * Demonstrates operations on Tree implementations:
 * - LinkedBinaryTree construction
 * - Node inspection (depth, height, isInternal, isExternal)
 * - Traversal algorithms (Preorder, Inorder, Postorder, Breadth-First)
 * - Tree updates (addRoot, addLeft, addRight, set, remove)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("               TREE DEMONSTRATION                 ");
        System.out.println("==================================================");

        // 1. Build an Arithmetic Expression Binary Tree: ((2 * 3) + (8 / 4))
        //
        //               [ + ]
        //              /     \
        //          [ * ]     [ / ]
        //          /   \     /   \
        //        [2]   [3] [8]   [4]
        //
        System.out.println("\n--- 1. Building Expression Tree: ((2 * 3) + (8 / 4)) ---");
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();

        Position<String> root = tree.addRoot("+");
        Position<String> mult = tree.addLeft(root, "*");
        Position<String> div = tree.addRight(root, "/");

        Position<String> num2 = tree.addLeft(mult, "2");
        Position<String> num3 = tree.addRight(mult, "3");

        Position<String> num8 = tree.addLeft(div, "8");
        Position<String> num4 = tree.addRight(div, "4");

        System.out.println("Tree size: " + tree.size());
        System.out.println("Tree height: " + tree.height(tree.root()));
        System.out.println("Depth of node '2': " + tree.depth(num2));
        System.out.println("Is root internal? " + tree.isInternal(root));
        System.out.println("Is '4' external (leaf)? " + tree.isExternal(num4));

        // 2. Traversal Demonstrations
        System.out.println("\n--- 2. Tree Traversals ---");

        // Preorder: Root -> Left -> Right (Prefix notation)
        System.out.print("Preorder Traversal (Prefix):     ");
        for (Position<String> p : tree.preorder()) {
            System.out.print(p.getElement() + " ");
        }
        System.out.println();

        // Inorder: Left -> Root -> Right (Infix notation)
        System.out.print("Inorder Traversal (Infix):       ");
        for (Position<String> p : tree.inorder()) {
            System.out.print(p.getElement() + " ");
        }
        System.out.println();

        // Postorder: Left -> Right -> Root (Postfix / Reverse Polish)
        System.out.print("Postorder Traversal (Postfix):   ");
        for (Position<String> p : tree.postorder()) {
            System.out.print(p.getElement() + " ");
        }
        System.out.println();

        // Breadth-First: Level-by-level
        System.out.print("Breadth-First Traversal (Levels):");
        for (Position<String> p : tree.breadthfirst()) {
            System.out.print(" " + p.getElement());
        }
        System.out.println();

        // 3. Tree Modification Operations
        System.out.println("\n--- 3. Tree Mutations ---");
        // Update an element with set()
        String oldVal = tree.set(num3, "5"); // expression becomes ((2 * 5) + (8 / 4))
        System.out.println("Replaced '" + oldVal + "' with '" + num3.getElement() + "'");
        System.out.print("New Inorder Traversal: ");
        for (Position<String> p : tree.inorder()) {
            System.out.print(p.getElement() + " ");
        }
        System.out.println();

        // Remove a leaf
        System.out.println("Removing leaf '8': " + tree.remove(num8));
        System.out.println("Size after removal: " + tree.size());
        System.out.print("Breadth-First after removing 8: ");
        for (Position<String> p : tree.breadthfirst()) {
            System.out.print(p.getElement() + " ");
        }
        System.out.println();
    }
}
