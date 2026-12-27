package com.company.Java14;

/**
 * Java 14: Switch Expressions (standard, was preview in Java 12-13).
 * Switch can now be used as an expression that returns a value.
 * Arrow labels eliminate fall-through bugs.
 */
public class SwitchExpressions {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    public static void main(String[] args) {
        for (Day day : Day.values()) {
            System.out.println(day + ": " + getDayType(day) + ", hours=" + getWorkHours(day));
        }
    }

    static String getDayType(Day day) {
        // Java 8 switch statement — verbose, fall-through risk
        // switch (day) {
        //     case SAT: case SUN: return "Weekend";
        //     default: return "Weekday";
        // }

        // Java 14 switch expression with arrow labels (no fall-through)
        return switch (day) {
            case SAT, SUN -> "Weekend";
            default -> "Weekday";
        };
    }

    static int getWorkHours(Day day) {
        // yield keyword exits a switch expression block with a value
        return switch (day) {
            case MON, TUE, WED, THU -> 8;
            case FRI -> {
                System.out.print("  [Short Friday] ");
                yield 6;
            }
            case SAT, SUN -> 0;
        };
    }

    static String describeNumber(int n) {
        // Switch expression over primitives
        return switch (n) {
            case 0 -> "zero";
            case 1, 2, 3 -> "small positive";
            default -> n > 0 ? "large positive" : "negative";
        };
    }
}
