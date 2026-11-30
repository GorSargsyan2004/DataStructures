package am.aua.Map;

/**
 * Demonstrates operations on Map implementations:
 * - UnsortedTableMap
 * - SortedTableMap
 * - AVLMap (Self-balancing AVL Tree Map)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("               MAP DEMONSTRATION                  ");
        System.out.println("==================================================");

        // 1. UnsortedTableMap Demonstration
        System.out.println("\n--- 1. UnsortedTableMap Demonstration ---");
        Map<String, Integer> unsortedMap = new UnsortedTableMap<>();
        unsortedMap.put("Alice", 95);
        unsortedMap.put("Bob", 82);
        unsortedMap.put("Charlie", 88);
        unsortedMap.put("Diana", 91);

        System.out.println("Initial size: " + unsortedMap.size());
        System.out.println("Get Bob: " + unsortedMap.get("Bob"));

        // Overwrite existing key
        Integer oldGrade = unsortedMap.put("Bob", 89);
        System.out.println("Updated Bob (old grade: " + oldGrade + ", new grade: " + unsortedMap.get("Bob") + ")");

        // Remove key
        System.out.println("Removed Charlie: " + unsortedMap.remove("Charlie"));
        System.out.println("Contains Charlie? " + (unsortedMap.get("Charlie") != null));

        System.out.println("Entries in UnsortedTableMap:");
        for (Entry<String, Integer> e : unsortedMap.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        // 2. SortedTableMap Demonstration (Binary Search based)
        System.out.println("\n--- 2. SortedTableMap Demonstration ---");
        SortedMap<Integer, String> sortedMap = new SortedTableMap<>();
        sortedMap.put(101, "Intro to CS");
        sortedMap.put(121, "Data Structures");
        sortedMap.put(201, "Algorithms");
        sortedMap.put(110, "Discrete Math");
        sortedMap.put(222, "Databases");

        System.out.println("First Entry: " + sortedMap.firstEntry().getKey() + " (" + sortedMap.firstEntry().getValue() + ")");
        System.out.println("Last Entry: " + sortedMap.lastEntry().getKey() + " (" + sortedMap.lastEntry().getValue() + ")");
        System.out.println("Floor Entry for 115: " + sortedMap.floorEntry(115).getKey());
        System.out.println("Ceiling Entry for 115: " + sortedMap.ceilingEntry(115).getKey());
        System.out.println("Lower Entry for 121: " + sortedMap.lowerEntry(121).getKey());
        System.out.println("Higher Entry for 121: " + sortedMap.higherEntry(121).getKey());

        System.out.println("SubMap [110, 222):");
        for (Entry<Integer, String> e : sortedMap.subMap(110, 222)) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        // 3. AVLMap Demonstration (Balanced Binary Search Tree)
        System.out.println("\n--- 3. AVLMap (Self-Balancing Tree Map) ---");
        SortedMap<Integer, String> avlMap = new AVLMap<>();
        // Insert items in sorted order (which would degenerate an ordinary BST into a linked list)
        int[] keys = {10, 20, 30, 40, 50, 25, 35};
        for (int k : keys) {
            avlMap.put(k, "Node-" + k);
        }

        System.out.println("AVL Map size: " + avlMap.size());
        System.out.println("Get 30: " + avlMap.get(30));
        System.out.println("Floor for 27: " + avlMap.floorEntry(27).getKey());
        System.out.println("Ceiling for 27: " + avlMap.ceilingEntry(27).getKey());

        System.out.println("In-order entry listing from AVL Map:");
        for (Entry<Integer, String> e : avlMap.entrySet()) {
            System.out.print("[" + e.getKey() + ":" + e.getValue() + "] ");
        }
        System.out.println();

        // Removal with rebalancing
        System.out.println("Removing 40: " + avlMap.remove(40));
        System.out.println("Size after removal: " + avlMap.size());
        System.out.print("Remaining entries: ");
        for (Entry<Integer, String> e : avlMap.entrySet()) {
            System.out.print(e.getKey() + " ");
        }
        System.out.println();
    }
}
