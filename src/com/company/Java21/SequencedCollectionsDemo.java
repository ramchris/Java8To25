package com.company.Java21;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;

/**
 * Java 21 (LTS): Sequenced Collections.
 * New interfaces added to the collections hierarchy:
 * SequencedCollection, SequencedSet, SequencedMap.
 *
 * Before Java 21, there was no uniform API for first/last element access
 * across List, Deque, SortedSet, etc. Each had different methods.
 */
public class SequencedCollectionsDemo {

    public static void main(String[] args) {
        demonstrateSequencedCollection();
        demonstrateSequencedSet();
        demonstrateSequencedMap();
    }

    static void demonstrateSequencedCollection() {
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Carol", "Dave"));

        // Java 8: names.get(0) for first, names.get(names.size()-1) for last
        // Java 21: uniform API via SequencedCollection
        SequencedCollection<String> seq = names;

        System.out.println("First: " + seq.getFirst());   // Alice
        System.out.println("Last:  " + seq.getLast());    // Dave

        seq.addFirst("Zara");   // Zara, Alice, Bob, Carol, Dave
        seq.addLast("Eve");     // Zara, Alice, Bob, Carol, Dave, Eve

        System.out.println("After addFirst/addLast: " + names);

        // reversed() returns a reversed view (not a copy)
        System.out.print("Reversed: ");
        seq.reversed().forEach(n -> System.out.print(n + " "));
        System.out.println();

        seq.removeFirst();
        seq.removeLast();
        System.out.println("After removeFirst/Last: " + names);
    }

    static void demonstrateSequencedSet() {
        LinkedHashSet<Integer> set = new LinkedHashSet<>(List.of(10, 20, 30, 40, 50));
        SequencedSet<Integer> seq = set;

        // Java 8: had to iterate or convert to list to get first/last
        System.out.println("\nFirst element: " + seq.getFirst()); // 10
        System.out.println("Last element:  " + seq.getLast());   // 50

        System.out.print("Reversed set: ");
        seq.reversed().forEach(n -> System.out.print(n + " "));
        System.out.println();
    }

    static void demonstrateSequencedMap() {
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        SequencedMap<String, Integer> seq = map;

        // Java 8: needed map.entrySet().iterator().next() for first entry
        System.out.println("\nFirst entry: " + seq.firstEntry());  // one=1
        System.out.println("Last entry:  " + seq.lastEntry());    // three=3

        seq.putFirst("zero", 0);
        seq.putLast("four", 4);
        System.out.println("After putFirst/Last: " + map);

        // Reversed map view
        System.out.println("Reversed map: " + seq.reversed());
    }
}
