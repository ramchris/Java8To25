package com.company.Java21;

import java.util.List;

/**
 * Java 21 (LTS): Pattern Matching for switch (standard).
 * Combines switch expressions with type patterns and guarded patterns.
 * When used with sealed types, the switch can be exhaustive without 'default'.
 */
public class PatternMatchingSwitchDemo {

    sealed interface Shape permits PatternMatchingSwitchDemo.Circle,
            PatternMatchingSwitchDemo.Rectangle, PatternMatchingSwitchDemo.Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    sealed interface JsonValue permits JsonNull, JsonBool, JsonNumber, JsonString, JsonArray {}
    record JsonNull() implements JsonValue {}
    record JsonBool(boolean value) implements JsonValue {}
    record JsonNumber(double value) implements JsonValue {}
    record JsonString(String value) implements JsonValue {}
    record JsonArray(List<JsonValue> elements) implements JsonValue {}

    public static void main(String[] args) {
        List<Shape> shapes = List.of(
                new Circle(5),
                new Rectangle(3, 4),
                new Triangle(6, 8),
                new Circle(0)
        );
        shapes.forEach(s -> System.out.printf("%s -> area=%.2f%n", s, area(s)));

        System.out.println();

        List<Object> mixed = List.of(42, "hello", 3.14, true, List.of(1, 2), (Object) null);
        mixed.forEach(o -> System.out.println(formatObject(o)));

        System.out.println();

        List<JsonValue> json = List.of(
                new JsonNull(),
                new JsonBool(true),
                new JsonNumber(42.5),
                new JsonString("world"),
                new JsonArray(List.of(new JsonNumber(1), new JsonNumber(2)))
        );
        json.forEach(v -> System.out.println(toJsonString(v)));
    }

    static double area(Shape shape) {
        // Pattern matching switch — exhaustive because Shape is sealed
        // No 'default' needed; compiler verifies all cases are covered
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    static String formatObject(Object obj) {
        // Guarded patterns: 'when' clause adds extra conditions
        return switch (obj) {
            case Integer i when i < 0 -> "negative int: " + i;
            case Integer i             -> "positive int: " + i;
            case String s when s.isBlank() -> "blank string";
            case String s              -> "string: \"" + s + "\"";
            case Double d              -> "double: " + d;
            case Boolean b             -> "bool: " + b;
            case null                  -> "null value";
            default                    -> "other: " + obj;
        };
    }

    static String toJsonString(JsonValue value) {
        return switch (value) {
            case JsonNull()      -> "null";
            case JsonBool(var b) -> String.valueOf(b);
            case JsonNumber(var n) -> n % 1 == 0 ? String.valueOf((long) n) : String.valueOf(n);
            case JsonString(var s) -> "\"" + s + "\"";
            case JsonArray(var elems) -> elems.stream()
                    .map(PatternMatchingSwitchDemo::toJsonString)
                    .collect(java.util.stream.Collectors.joining(", ", "[", "]"));
        };
    }
}
