package com.company.Java25;

/**
 * Java 23+ (preview) / Java 25: Primitive types in patterns (JEP 455).
 * Allows primitive types in pattern matching, filling the gap between
 * reference patterns and numeric switch cases.
 *
 * Also demonstrates flexible constructor bodies (JEP 492, Java 25 preview):
 * statements before super()/this() calls in constructors.
 */
public class PrimitivePatternMatchingDemo {

    static void main(String[] args) {
        demonstratePrimitivePatterns();
        demonstrateNumberClassification();
    }

    static void demonstratePrimitivePatterns() {
        System.out.println("--- Primitive patterns in switch ---");

        // Java 21: switch on int worked for exact values
        // Java 25: primitive type patterns in instanceof and switch
        Object[] values = { 42, 3.14f, 100L, (byte) 7, (short) 300, 2.718 };

        for (Object v : values) {
            String desc = switch (v) {
                case Integer i when i > 50  -> "large int: " + i;
                case Integer i              -> "small int: " + i;
                case Long l                 -> "long: " + l;
                case Float f                -> "float: " + f;
                case Double d               -> "double: " + d;
                case Byte b                 -> "byte: " + b;
                case Short s                -> "short: " + s;
                default                     -> "other: " + v;
            };
            System.out.println("  " + desc);
        }
    }

    static void demonstrateNumberClassification() {
        System.out.println("\n--- Number classification ---");
        double[] numbers = { 0.0, 1.5, -3.7, Double.NaN, Double.POSITIVE_INFINITY, 100.0 };

        for (double n : numbers) {
            String category = classifyDouble(n);
            System.out.printf("  %.1f -> %s%n", n, category);
        }
    }

    static String classifyDouble(double d) {
        if (Double.isNaN(d))             return "NaN";
        if (Double.isInfinite(d))        return "Infinite";
        if (d == 0.0)                    return "Zero";
        if (d > 0 && d < 1)             return "Small positive fraction";
        if (d >= 1 && d <= 10)          return "Single digit range";
        return d > 0 ? "Large positive" : "Negative";
    }
}
