package com.company.Java9;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Java 9: Immutable collection factory methods.
 * Java 8: Collections.unmodifiableList(Arrays.asList(...))
 * Java 9: List.of(...), Set.of(...), Map.of(...)
 */
public class CollectionFactoryMethods {

    public static void main(String[] args) {
        // Java 8 style
        // List<String> names = Collections.unmodifiableList(Arrays.asList("Alice", "Bob", "Carol"));

        List<String> names = List.of("Alice", "Bob", "Carol");
        Set<Integer> ids = Set.of(1, 2, 3, 4, 5);
        Map<String, Integer> scores = Map.of(
                "Alice", 95,
                "Bob", 87,
                "Carol", 92
        );

        System.out.println("Names: " + names);
        System.out.println("IDs: " + ids);
        System.out.println("Scores: " + scores);

        // Map.entry for map with more than 10 entries
        Map<String, String> capitals = Map.ofEntries(
                Map.entry("USA", "Washington D.C."),
                Map.entry("UK", "London"),
                Map.entry("France", "Paris"),
                Map.entry("Germany", "Berlin"),
                Map.entry("Japan", "Tokyo"),
                Map.entry("India", "New Delhi"),
                Map.entry("Brazil", "Brasilia"),
                Map.entry("Canada", "Ottawa"),
                Map.entry("Australia", "Canberra"),
                Map.entry("China", "Beijing"),
                Map.entry("Russia", "Moscow")
        );
        System.out.println("Capitals count: " + capitals.size());
    }
}
