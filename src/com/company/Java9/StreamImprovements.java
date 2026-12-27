package com.company.Java9;

import java.util.List;
import java.util.stream.Stream;

/**
 * Java 9: Stream API improvements.
 * New methods: takeWhile(), dropWhile(), iterate() with predicate, ofNullable()
 */
public class StreamImprovements {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // takeWhile: takes elements while predicate is true (stops at first false)
        System.out.print("takeWhile < 5: ");
        numbers.stream()
                .takeWhile(n -> n < 5)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // dropWhile: drops elements while predicate is true, then takes the rest
        System.out.print("dropWhile < 5: ");
        numbers.stream()
                .dropWhile(n -> n < 5)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Java 8: Stream.iterate(seed, unaryOp) — infinite stream, needs limit()
        // Java 9: Stream.iterate(seed, predicate, unaryOp) — finite stream
        System.out.print("iterate with predicate: ");
        Stream.iterate(1, n -> n <= 10, n -> n + 2)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Stream.ofNullable: empty stream for null, single-element stream otherwise
        String value = null;
        long count = Stream.ofNullable(value).count();
        System.out.println("ofNullable(null) count: " + count); // 0

        Stream.ofNullable("hello")
                .forEach(s -> System.out.println("ofNullable(\"hello\"): " + s));
    }
}
