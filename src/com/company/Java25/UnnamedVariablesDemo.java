package com.company.Java25;

import java.util.List;
import java.util.Map;

/**
 * Java 22+: Unnamed Variables and Patterns (JEP 456, standard in Java 22).
 * Use '_' (underscore) for variables whose value you don't need.
 * Makes intent clear: "I know there's a value here, but I don't use it."
 */
public class UnnamedVariablesDemo {

    record Point(int x, int y) {}
    record Person(String name, int age, String email) {}
    sealed interface Result<T> permits UnnamedVariablesDemo.Ok, UnnamedVariablesDemo.Err {}
    record Ok<T>(T value) implements Result<T> {}
    record Err<T>(String message) implements Result<T> {}

    public static void main(String[] args) {
        demonstrateCatchBlocks();
        demonstratePatternMatching();
        demonstrateLoops();
        demonstrateRecordDeconstruction();
    }

    static void demonstrateCatchBlocks() {
        // Java 8: catch (Exception e) — 'e' is declared but never used (compiler warning)
        // Java 22: use '_' to signal the exception is intentionally ignored
        System.out.println("--- Catch blocks ---");
        try {
            int result = Integer.parseInt("not-a-number");
        } catch (NumberFormatException _) {
            System.out.println("Not a valid number (exception details not needed)");
        }

        // Multiple catch with unnamed
        try {
            String s = null;
            s.length();
        } catch (NullPointerException _) {
            System.out.println("Null encountered");
        } catch (Exception _) {
            System.out.println("Some other exception");
        }
    }

    static void demonstratePatternMatching() {
        System.out.println("\n--- Pattern matching ---");
        List<Result<Integer>> results = List.of(
                new Ok<>(42),
                new Err<>("something went wrong"),
                new Ok<>(100)
        );

        for (Result<Integer> r : results) {
            // '_' as unnamed pattern — we match the type but don't bind the component
            switch (r) {
                case Ok(var value)  -> System.out.println("Success: " + value);
                case Err(var msg)   -> System.out.println("Error: " + msg);
            }
        }
    }

    static void demonstrateLoops() {
        System.out.println("\n--- Loops ---");
        List<String> items = List.of("a", "b", "c", "d", "e");

        // Java 8: for (String s : items) — 's' used only for counting
        // Java 22: '_' signals we only care about iteration count
        int count = 0;
        for (var _ : items) {
            count++;
        }
        System.out.println("Item count: " + count);

        // Count entries in a map matching a predicate (only key matters)
        Map<String, Integer> scores = Map.of("Alice", 90, "Bob", 70, "Carol", 85);
        long passingCount = scores.entrySet().stream()
                .filter(e -> e.getValue() >= 80)
                .count();
        System.out.println("Passing scores: " + passingCount);
    }

    static void demonstrateRecordDeconstruction() {
        System.out.println("\n--- Record deconstruction ---");
        List<Person> people = List.of(
                new Person("Alice", 30, "alice@example.com"),
                new Person("Bob", 17, "bob@example.com"),
                new Person("Carol", 25, "carol@example.com")
        );

        // We only care about name and age, not email — use '_' for email
        for (var person : people) {
            if (person instanceof Person(var name, var age, _) && age >= 18) {
                System.out.println(name + " is an adult (age " + age + ")");
            }
        }
    }
}
