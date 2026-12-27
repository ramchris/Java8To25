package com.company.Java21;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Joiner;

/**
 * Java 25 (standard): Structured Concurrency (JEP 505).
 * Treats a group of related tasks as a single unit of work.
 * When the scope closes, all subtasks are guaranteed to be done.
 * If one fails, others are cancelled — no orphaned threads.
 *
 * Compare to FutureTaskExample.java (Java 8 style):
 * - No manual Future tracking
 * - Automatic cleanup of sibling tasks on failure
 * - Clear parent-child thread relationship
 *
 * Java 25 API: StructuredTaskScope.open(Joiner) replaces the old
 * ShutdownOnFailure/ShutdownOnSuccess nested classes from Java 21 preview.
 */
public class StructuredConcurrencyDemo {

    record UserProfile(String name, String email) {}
    record UserOrders(String userId, int orderCount) {}
    record UserDashboard(UserProfile profile, UserOrders orders) {}

    static void main() throws Throwable {
        String userId = "user-123";

        // allSuccessfulOrThrow: waits for all subtasks, throws if any fail
        try (var scope = StructuredTaskScope.open(Joiner.allSuccessfulOrThrow())) {
            var profileTask = scope.fork(() -> fetchProfile(userId));
            var ordersTask  = scope.fork(() -> fetchOrders(userId));

            scope.join(); // waits for all; throws if any subtask failed

            // Both tasks completed successfully — safe to call .get()
            var dashboard = new UserDashboard(profileTask.get(), ordersTask.get());
            System.out.println("Dashboard loaded for: " + dashboard.profile().name());
            System.out.println("Orders: " + dashboard.orders().orderCount());
        }

        // anySuccessfulResultOrThrow: returns as soon as the first subtask succeeds
        try (var scope = StructuredTaskScope.<String, String>open(Joiner.anySuccessfulResultOrThrow())) {
            scope.fork(() -> fetchFromPrimary());
            scope.fork(() -> fetchFromFallback());

            String result = scope.join();
            System.out.println("Got result: " + result);
        }
    }

    static UserProfile fetchProfile(String userId) throws InterruptedException {
        Thread.sleep(100); // simulated network call
        return new UserProfile("Alice", "alice@example.com");
    }

    static UserOrders fetchOrders(String userId) throws InterruptedException {
        Thread.sleep(150); // simulated network call
        return new UserOrders(userId, 42);
    }

    static String fetchFromPrimary() throws InterruptedException {
        Thread.sleep(200); // primary is slower
        return "result from primary";
    }

    static String fetchFromFallback() throws InterruptedException {
        Thread.sleep(50); // fallback is faster
        return "result from fallback";
    }
}
