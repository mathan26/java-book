package com.example.corejava.collections;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Collections Framework Examples
 * 
 * Demonstrates Java Collections:
 * - List (ArrayList, LinkedList, Vector)
 * - Set (HashSet, LinkedHashSet, TreeSet)
 * - Map (HashMap, LinkedHashMap, TreeMap, Hashtable)
 * - Queue (PriorityQueue, ArrayDeque)
 * - Iterators
 */
public class CollectionsExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Collections Framework Examples ===\n");
        
        // Example 1: ArrayList
        example1_ArrayList();
        
        // Example 2: LinkedList
        example2_LinkedList();
        
        // Example 3: HashSet vs LinkedHashSet vs TreeSet
        example3_SetTypes();
        
        // Example 4: HashMap vs LinkedHashMap vs TreeMap
        example4_MapTypes();
        
        // Example 5: PriorityQueue
        example5_PriorityQueue();
        
        // Example 6: ArrayDeque
        example6_ArrayDeque();
        
        // Example 7: Iterator and ListIterator
        example7_Iterators();
        
        // Example 8: Collections utility methods
        example8_CollectionsUtility();
        
        // Example 9: HashMap internal working
        example9_HashMapInternals();
    }
    
    /**
     * Example 1: ArrayList - Dynamic array
     */
    private static void example1_ArrayList() {
        System.out.println("Example 1: ArrayList");
        System.out.println("------------------");
        
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Apple"); // Allows duplicates
        
        System.out.println("List: " + list);
        System.out.println("Size: " + list.size());
        System.out.println("Contains 'Apple': " + list.contains("Apple"));
        System.out.println("Index of 'Banana': " + list.indexOf("Banana"));
        
        // Iterate
        for (String item : list) {
            System.out.println("Item: " + item);
        }
        
        System.out.println();
    }
    
    /**
     * Example 2: LinkedList - Doubly linked list
     */
    private static void example2_LinkedList() {
        System.out.println("Example 2: LinkedList");
        System.out.println("-------------------");
        
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(5); // Add at beginning
        list.addLast(40); // Add at end
        
        System.out.println("List: " + list);
        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());
        System.out.println("Removed: " + list.removeFirst());
        System.out.println("After removal: " + list);
        
        System.out.println();
    }
    
    /**
     * Example 3: Set types - HashSet, LinkedHashSet, TreeSet
     */
    private static void example3_SetTypes() {
        System.out.println("Example 3: Set Types");
        System.out.println("------------------");
        
        // HashSet - No order, fastest
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Apple"); // Duplicate ignored
        System.out.println("HashSet (no order): " + hashSet);
        
        // LinkedHashSet - Insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Apple");
        linkedHashSet.add("Banana");
        linkedHashSet.add("Cherry");
        System.out.println("LinkedHashSet (insertion order): " + linkedHashSet);
        
        // TreeSet - Sorted order
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Apple");
        treeSet.add("Banana");
        treeSet.add("Cherry");
        System.out.println("TreeSet (sorted order): " + treeSet);
        
        System.out.println();
    }
    
    /**
     * Example 4: Map types - HashMap, LinkedHashMap, TreeMap
     */
    private static void example4_MapTypes() {
        System.out.println("Example 4: Map Types");
        System.out.println("------------------");
        
        // HashMap - No order, fastest
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Apple", 1);
        hashMap.put("Banana", 2);
        hashMap.put("Cherry", 3);
        System.out.println("HashMap: " + hashMap);
        System.out.println("Value for 'Apple': " + hashMap.get("Apple"));
        
        // LinkedHashMap - Insertion order
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Apple", 1);
        linkedHashMap.put("Banana", 2);
        linkedHashMap.put("Cherry", 3);
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);
        
        // TreeMap - Sorted order
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Apple", 1);
        treeMap.put("Banana", 2);
        treeMap.put("Cherry", 3);
        System.out.println("TreeMap (sorted order): " + treeMap);
        
        // Hashtable - Synchronized, legacy
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("Apple", 1);
        hashtable.put("Banana", 2);
        System.out.println("Hashtable (synchronized): " + hashtable);
        
        System.out.println();
    }
    
    /**
     * Example 5: PriorityQueue - Priority-based queue
     */
    private static void example5_PriorityQueue() {
        System.out.println("Example 5: PriorityQueue");
        System.out.println("----------------------");
        
        // Natural ordering (min-heap)
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        pq.offer(5);
        
        System.out.println("PriorityQueue: " + pq);
        System.out.println("Poll (smallest first):");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();
        
        // Custom comparator (max-heap)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.offer(30);
        maxHeap.offer(10);
        maxHeap.offer(20);
        maxHeap.offer(5);
        
        System.out.println("Max-heap (poll largest first):");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");
        }
        System.out.println();
        System.out.println();
    }
    
    /**
     * Example 6: ArrayDeque - Double-ended queue
     */
    private static void example6_ArrayDeque() {
        System.out.println("Example 6: ArrayDeque");
        System.out.println("---------------------");
        
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.add("First");
        deque.add("Second");
        deque.addFirst("Zero");
        deque.addLast("Third");
        
        System.out.println("Deque: " + deque);
        System.out.println("First: " + deque.peekFirst());
        System.out.println("Last: " + deque.peekLast());
        System.out.println("Remove first: " + deque.pollFirst());
        System.out.println("Remove last: " + deque.pollLast());
        System.out.println("After removal: " + deque);
        
        System.out.println();
    }
    
    /**
     * Example 7: Iterator and ListIterator
     */
    private static void example7_Iterators() {
        System.out.println("Example 7: Iterator and ListIterator");
        System.out.println("-----------------------------------");
        
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        
        // Iterator - Forward only
        Iterator<String> iterator = list.iterator();
        System.out.println("Iterator (forward):");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        
        // ListIterator - Bidirectional
        ListIterator<String> listIterator = list.listIterator();
        System.out.println("\nListIterator (forward):");
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
        
        System.out.println("ListIterator (backward):");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
        
        System.out.println();
    }
    
    /**
     * Example 8: Collections utility methods
     */
    private static void example8_CollectionsUtility() {
        System.out.println("Example 8: Collections Utility Methods");
        System.out.println("-------------------------------------");
        
        List<Integer> list = new ArrayList<>();
        list.add(30);
        list.add(10);
        list.add(20);
        list.add(40);
        
        System.out.println("Original: " + list);
        
        Collections.sort(list);
        System.out.println("Sorted: " + list);
        
        Collections.reverse(list);
        System.out.println("Reversed: " + list);
        
        Collections.shuffle(list);
        System.out.println("Shuffled: " + list);
        
        System.out.println("Max: " + Collections.max(list));
        System.out.println("Min: " + Collections.min(list));
        
        Collections.swap(list, 0, 1);
        System.out.println("After swap: " + list);
        
        System.out.println();
    }
    
    /**
     * Example 9: HashMap internal working
     */
    private static void example9_HashMapInternals() {
        System.out.println("Example 9: HashMap Internal Working");
        System.out.println("----------------------------------");
        
        Map<String, Integer> map = new HashMap<>();
        
        // HashMap uses hashCode() and equals()
        map.put("Apple", 1);
        map.put("Banana", 2);
        map.put("Cherry", 3);
        
        // Key points:
        // 1. Uses hashCode() to find bucket
        // 2. Uses equals() to find exact key in bucket
        // 3. Load factor: 0.75 (default)
        // 4. Initial capacity: 16 (default)
        // 5. Collision handling: Linked list or tree (Java 8+)
        
        System.out.println("HashMap size: " + map.size());
        System.out.println("HashMap keys: " + map.keySet());
        System.out.println("HashMap values: " + map.values());
        System.out.println("HashMap entries: " + map.entrySet());
        
        // Iterate entries
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
        
        System.out.println();
    }
}

