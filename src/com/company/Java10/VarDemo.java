package com.company.Java10;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Java 10: Local Variable Type Inference (var).
 * var lets the compiler infer the type of local variables.
 * It is NOT dynamic typing — the type is fixed at compile time.
 */
public class VarDemo {

    public static void main(String[] args) {
        // Java 8: ArrayList<String> names = new ArrayList<>();
        var names = new ArrayList<String>();
        names.add("Alice");
        names.add("Bob");
        names.add("Carol");

        // Java 8: for (String name : names)
        for (var name : names) {
            System.out.println("Name: " + name);
        }

        // var with complex generic types — reduces verbosity
        // Java 8: Map<String, List<Integer>> groupedScores = new HashMap<>();
        var groupedScores = new HashMap<String, List<Integer>>();
        groupedScores.put("Alice", List.of(95, 87, 91));
        groupedScores.put("Bob", List.of(70, 82, 88));

        for (var entry : groupedScores.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // var in try-with-resources
        // var reader = Files.newBufferedReader(Path.of("file.txt"));

        // var cannot be used for fields, method parameters, or return types
        // var cannot be used with null directly (type would be unknown)
        // var nullValue = null; // COMPILE ERROR

        demonstrateTypes();
    }

    static void demonstrateTypes() {
        var i = 42;          // int
        var d = 3.14;        // double
        var s = "hello";     // String
        var list = List.of(1, 2, 3); // List<Integer>

        System.out.println(i + " " + d + " " + s + " " + list);
    }
}
