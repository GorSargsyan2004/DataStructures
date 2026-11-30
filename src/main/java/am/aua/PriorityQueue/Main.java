package am.aua.PriorityQueue;

import java.util.Comparator;

/**
 * Demonstrates operations on Priority Queue implementations:
 * - UnsortedPriorityQueue
 * - SortedPriorityQueue
 * - HeapPriorityQueue (including bottom-up heap construction)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("          PRIORITY QUEUE DEMONSTRATION            ");
        System.out.println("==================================================");

        // 1. HeapPriorityQueue Demonstration
        System.out.println("\n--- 1. HeapPriorityQueue (Min-Heap) ---");
        PriorityQueue<Integer, String> heapPQ = new HeapPriorityQueue<>();
        heapPQ.insert(5, "Write unit tests");
        heapPQ.insert(9, "Refactor legacy code");
        heapPQ.insert(1, "Fix critical production bug");
        heapPQ.insert(3, "Submit homework");
        heapPQ.insert(7, "Read lecture slides");

        System.out.println("Initial size: " + heapPQ.size());
        System.out.println("Current min (highest priority): [" + heapPQ.min().getKey() + " -> " + heapPQ.min().getValue() + "]");

        System.out.println("Removing elements in priority order:");
        while (!heapPQ.isEmpty()) {
            Entry<Integer, String> entry = heapPQ.removeMin();
            System.out.println("  Processed: Priority " + entry.getKey() + " - " + entry.getValue());
        }

        // 2. Bottom-up Heap Construction (Heapify)
        System.out.println("\n--- 2. Bottom-Up Heap Construction (O(n) Heapify) ---");
        Integer[] keys = {15, 10, 20, 8, 12, 25, 6};
        String[] values = {"Task 15", "Task 10", "Task 20", "Task 8", "Task 12", "Task 25", "Task 6"};
        HeapPriorityQueue<Integer, String> bottomUpHeap = new HeapPriorityQueue<>(keys, values);
        System.out.println("Bottom-up heap size: " + bottomUpHeap.size());
        System.out.print("Extraction order: ");
        while (!bottomUpHeap.isEmpty()) {
            System.out.print(bottomUpHeap.removeMin().getKey() + " ");
        }
        System.out.println();

        // 3. Unsorted vs Sorted Priority Queue Comparison
        System.out.println("\n--- 3. Unsorted vs Sorted Priority Queue ---");
        PriorityQueue<Integer, String> unsortedPQ = new UnsortedPriorityQueue<>();
        PriorityQueue<Integer, String> sortedPQ = new SortedPriorityQueue<>();

        int[] sampleKeys = {40, 10, 30, 20, 50};
        for (int k : sampleKeys) {
            unsortedPQ.insert(k, "Val " + k);
            sortedPQ.insert(k, "Val " + k);
        }

        System.out.println("Unsorted PQ extraction order:");
        while (!unsortedPQ.isEmpty()) {
            System.out.print(unsortedPQ.removeMin().getKey() + " ");
        }
        System.out.println();

        System.out.println("Sorted PQ extraction order:");
        while (!sortedPQ.isEmpty()) {
            System.out.print(sortedPQ.removeMin().getKey() + " ");
        }
        System.out.println();

        // 4. Custom Comparator Demonstration (Max-Priority Queue)
        System.out.println("\n--- 4. Max-Priority Queue (Reverse Comparator) ---");
        Comparator<Integer> maxComparator = (a, b) -> b.compareTo(a);
        PriorityQueue<Integer, String> maxHeap = new HeapPriorityQueue<>(maxComparator);
        maxHeap.insert(10, "Bronze");
        maxHeap.insert(50, "Gold");
        maxHeap.insert(30, "Silver");

        System.out.println("Max-priority min() (greatest element): " + maxHeap.min().getKey() + " -> " + maxHeap.min().getValue());
        System.out.print("Extraction order (descending): ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.removeMin().getKey() + " ");
        }
        System.out.println();
    }
}
