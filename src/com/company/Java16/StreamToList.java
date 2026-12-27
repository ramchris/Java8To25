package com.company.Java16;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Java 16: Stream.toList() — shorthand for Collectors.toList().
 * Returns an unmodifiable list (unlike Collectors.toList() which is modifiable).
 */
public class StreamToList {

    public static void main(String[] args) {
        // Java 8: .collect(Collectors.toList()) — returns a mutable ArrayList
        List<Integer> mutableList = IntStream.rangeClosed(1, 5)
                .boxed()
                .collect(Collectors.toList());
        mutableList.add(6); // allowed — mutable
        System.out.println("Mutable list: " + mutableList);

        // Java 16: .toList() — returns an unmodifiable list
        List<Integer> immutableList = IntStream.rangeClosed(1, 5)
                .boxed()
                .toList();
        System.out.println("Immutable list: " + immutableList);

        try {
            immutableList.add(6); // throws UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify toList() result: " + e.getClass().getSimpleName());
        }

        // Practical usage
        List<String> names = List.of("alice", "bob", "carol", "dave");
        List<String> filtered = names.stream()
                .filter(n -> n.length() > 3)
                .map(String::toUpperCase)
                .toList();
        System.out.println("Filtered names: " + filtered);
    }
}
