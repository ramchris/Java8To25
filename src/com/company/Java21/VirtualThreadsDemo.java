package com.company.Java21;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Java 21 (LTS): Virtual Threads (Project Loom) — standard.
 *
 * Virtual threads are lightweight threads managed by the JVM, not the OS.
 * OS threads: ~1–2 MB stack, ~thousands per JVM.
 * Virtual threads: ~few KB, ~millions per JVM.
 *
 * Key use case: I/O-bound workloads. When a virtual thread blocks on I/O,
 * the carrier (OS) thread is released and can run other virtual threads.
 * This gives thread-per-request simplicity with reactive scalability.
 */
public class VirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {
        demonstrateCreation();
        comparePerformance();
    }

    static void demonstrateCreation() throws InterruptedException {
        // Java 8: Thread t = new Thread(runnable);
        // Java 21: several ways to create virtual threads

        // 1. Thread.ofVirtual()
        Thread vThread = Thread.ofVirtual()
                .name("my-virtual-thread")
                .start(() -> System.out.println("Running in: " + Thread.currentThread()));
        vThread.join();

        // 2. Thread.startVirtualThread(runnable)
        Thread.startVirtualThread(() ->
                System.out.println("Quick virtual thread: " + Thread.currentThread().isVirtual())
        ).join();

        // 3. Virtual thread executor — the preferred way for many tasks
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId + " on " + Thread.currentThread());
                    return taskId;
                });
            }
        } // executor.close() joins all submitted tasks
    }

    static void comparePerformance() throws InterruptedException {
        int taskCount = 10_000;

        // Platform threads (traditional)
        Instant start1 = Instant.now();
        try (var executor = Executors.newFixedThreadPool(200)) {
            AtomicInteger counter = new AtomicInteger();
            for (int i = 0; i < taskCount; i++) {
                executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(10)); // simulated I/O
                    counter.incrementAndGet();
                    return null;
                });
            }
        }
        Duration platformTime = Duration.between(start1, Instant.now());

        // Virtual threads
        Instant start2 = Instant.now();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            AtomicInteger counter = new AtomicInteger();
            for (int i = 0; i < taskCount; i++) {
                executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(10)); // simulated I/O
                    counter.incrementAndGet();
                    return null;
                });
            }
        }
        Duration virtualTime = Duration.between(start2, Instant.now());

        System.out.printf("%n--- Performance Comparison (%,d tasks, 10ms I/O each) ---%n", taskCount);
        System.out.printf("Platform threads (pool=200): %d ms%n", platformTime.toMillis());
        System.out.printf("Virtual threads:              %d ms%n", virtualTime.toMillis());
    }
}
