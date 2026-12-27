package com.company.Java9;

import java.util.Optional;

/**
 * Java 9: Optional improvements.
 * New methods: ifPresentOrElse(), or(), stream()
 */
public class OptionalImprovements {

    public static void main(String[] args) {
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty = Optional.empty();

        // Java 8: if (opt.isPresent()) { ... } else { ... }
        // Java 9: ifPresentOrElse
        present.ifPresentOrElse(
                v -> System.out.println("Present: " + v),
                () -> System.out.println("Was empty")
        );
        empty.ifPresentOrElse(
                v -> System.out.println("Present: " + v),
                () -> System.out.println("Was empty")
        );

        // Java 9: or() — returns this Optional if present, otherwise the supplied Optional
        // Java 8: opt.isPresent() ? opt : fallback
        Optional<String> result = empty.or(() -> Optional.of("fallback"));
        System.out.println("or() result: " + result.get());

        // Java 9: stream() — zero or one element stream from Optional
        long count = present.stream().count();
        System.out.println("present.stream() count: " + count); // 1

        present.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
