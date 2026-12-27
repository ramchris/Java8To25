package com.company.Java21;

import java.util.List;

/**
 * Java 21 (LTS): Record Patterns (standard).
 * Allows destructuring record components directly in pattern matching.
 * Eliminates manual accessor calls after matching.
 */
public class RecordPatternsDemo {

    record Point(double x, double y) {}
    record Line(Point start, Point end) {}
    record ColoredPoint(Point point, String color) {}

    sealed interface Expr permits Num, Add, Mul {}
    record Num(double value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Mul(Expr left, Expr right) implements Expr {}

    public static void main(String[] args) {
        demonstrateBasicDestructuring();
        demonstrateNestedPatterns();
        demonstrateExpressionEval();
    }

    static void demonstrateBasicDestructuring() {
        Object obj = new Point(3.0, 4.0);

        // Java 16 (instanceof pattern):
        // if (obj instanceof Point p) { double x = p.x(); double y = p.y(); }

        // Java 21 (record pattern — destructures in one step):
        if (obj instanceof Point(var x, var y)) {
            System.out.printf("Point: x=%.1f, y=%.1f, distance=%.2f%n",
                    x, y, Math.sqrt(x * x + y * y));
        }

        // In switch
        List<Object> objects = List.of(
                new Point(1, 2),
                new ColoredPoint(new Point(3, 4), "red"),
                new Line(new Point(0, 0), new Point(1, 1)),
                "not a shape"
        );

        for (Object o : objects) {
            String description = switch (o) {
                case Point(var x, var y) ->
                        String.format("Point(%.0f, %.0f)", x, y);
                case ColoredPoint(Point(var x, var y), var color) ->
                        String.format("%s point at (%.0f, %.0f)", color, x, y);
                case Line(Point(var x1, var y1), Point(var x2, var y2)) ->
                        String.format("Line from (%.0f,%.0f) to (%.0f,%.0f)", x1, y1, x2, y2);
                default -> "unknown: " + o;
            };
            System.out.println(description);
        }
    }

    static void demonstrateNestedPatterns() {
        ColoredPoint cp = new ColoredPoint(new Point(5, 10), "blue");

        // Java 16: required two instanceof checks
        // if (cp instanceof ColoredPoint colored) {
        //     Point p = colored.point(); double x = p.x(); ...
        // }

        // Java 21: nested record pattern in one expression
        if (cp instanceof ColoredPoint(Point(var x, var y), var color)) {
            System.out.printf("Nested: %s point at (%.0f, %.0f)%n", color, x, y);
        }
    }

    static void demonstrateExpressionEval() {
        // (2 + 3) * 4
        Expr expr = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        System.out.println("Expression result: " + eval(expr));
        System.out.println("Expression string: " + format(expr));
    }

    static double eval(Expr expr) {
        return switch (expr) {
            case Num(var v)             -> v;
            case Add(var l, var r)      -> eval(l) + eval(r);
            case Mul(var l, var r)      -> eval(l) * eval(r);
        };
    }

    static String format(Expr expr) {
        return switch (expr) {
            case Num(var v)             -> String.valueOf(v % 1 == 0 ? (long) v : v);
            case Add(var l, var r)      -> "(" + format(l) + " + " + format(r) + ")";
            case Mul(var l, var r)      -> "(" + format(l) + " * " + format(r) + ")";
        };
    }
}
