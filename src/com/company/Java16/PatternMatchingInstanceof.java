package com.company.Java16;

import java.util.List;

/**
 * Java 16: Pattern Matching for instanceof (standard, was preview in Java 14-15).
 * Eliminates the explicit cast after an instanceof check.
 */
public class PatternMatchingInstanceof {

    sealed interface Shape permits PatternMatchingInstanceof.Circle, PatternMatchingInstanceof.Rectangle, PatternMatchingInstanceof.Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    public static void main(String[] args) {
        List<Object> objects = List.of(
                "hello", 42, 3.14, List.of(1, 2, 3), new Circle(5.0), null
        );

        for (Object obj : objects) {
            describe(obj);
        }
    }

    static void describe(Object obj) {
        // Java 8:
        // if (obj instanceof String) {
        //     String s = (String) obj;  // redundant cast
        //     System.out.println("String of length " + s.length());
        // }

        // Java 16: pattern variable 's' is in scope within the if block
        if (obj instanceof String s) {
            System.out.println("String of length " + s.length() + ": \"" + s + "\"");
        } else if (obj instanceof Integer i) {
            System.out.println("Integer, doubled: " + (i * 2));
        } else if (obj instanceof Double d && d > 3.0) {
            // Pattern variable can be used in the same condition with &&
            System.out.println("Double > 3.0: " + d);
        } else if (obj instanceof List<?> list && !list.isEmpty()) {
            System.out.println("Non-empty List of size " + list.size());
        } else if (obj instanceof Circle c) {
            System.out.printf("Circle area: %.2f%n", Math.PI * c.radius() * c.radius());
        } else {
            System.out.println("Other: " + obj);
        }
    }
}
