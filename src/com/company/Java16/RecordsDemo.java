package com.company.Java16;

import java.util.List;

/**
 * Java 16: Records (standard, was preview in Java 14-15).
 * Records are immutable data classes. The compiler auto-generates:
 * constructor, getters (componentName()), equals(), hashCode(), toString().
 *
 * Compare to Human.java in Java8 package — 37 lines of boilerplate vs 1 line.
 */
public class RecordsDemo {

    // Java 8: class with private fields, constructor, getters, equals, hashCode, toString
    // Java 16: one-liner record
    record Point(double x, double y) {}

    record Person(String name, int age) {
        // Compact canonical constructor — validation without repeating parameter assignment
        Person {
            if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
            name = name.trim(); // can transform components before assignment
        }

        // Custom instance methods are allowed
        boolean isAdult() {
            return age >= 18;
        }

        // Static members allowed
        static Person unknown() {
            return new Person("Unknown", 0);
        }
    }

    // Records can implement interfaces
    interface Describable {
        String describe();
    }

    record Employee(String name, String department, double salary) implements Describable {
        @Override
        public String describe() {
            return name + " works in " + department + " earning $" + salary;
        }
    }

    public static void main(String[] args) {
        var p1 = new Point(3.0, 4.0);
        var p2 = new Point(3.0, 4.0);

        // Auto-generated accessor methods match component names (not getX())
        System.out.println("x=" + p1.x() + ", y=" + p1.y());

        // Auto-generated equals and hashCode
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // true

        // Auto-generated toString
        System.out.println(p1); // Point[x=3.0, y=4.0]

        var alice = new Person("  Alice  ", 30);
        System.out.println(alice);            // Person[name=Alice, age=30]
        System.out.println("isAdult: " + alice.isAdult());

        try {
            new Person("Bob", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        List<Employee> employees = List.of(
                new Employee("Tom", "Engineering", 95000),
                new Employee("Sara", "Marketing", 85000)
        );
        employees.stream()
                .map(Employee::describe)
                .forEach(System.out::println);
    }
}
