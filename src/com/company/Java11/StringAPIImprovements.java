package com.company.Java11;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Java 11 (LTS): New String methods.
 * isBlank(), lines(), strip(), stripLeading(), stripTrailing(), repeat()
 */
public class StringAPIImprovements {

    public static void main(String[] args) {
        // isBlank() — true if empty or contains only whitespace
        // Java 8: s.trim().isEmpty()
        System.out.println("isBlank:");
        System.out.println("  \"\".isBlank() = " + "".isBlank());
        System.out.println("  \"   \".isBlank() = " + "   ".isBlank());
        System.out.println("  \" hi \".isBlank() = " + " hi ".isBlank());

        // strip() — Unicode-aware whitespace removal (better than trim())
        // trim() only removes ASCII control chars <= '\u0020'
        System.out.println("\nstrip vs trim:");
        String padded = "  hello world  ";
        System.out.println("  strip():        \"" + padded.strip() + "\"");
        System.out.println("  stripLeading():  \"" + padded.stripLeading() + "\"");
        System.out.println("  stripTrailing(): \"" + padded.stripTrailing() + "\"");

        // repeat(n) — repeats the string n times
        // Java 8: String repeated = IntStream.range(0,3).mapToObj(i->"ab").collect(Collectors.joining());
        System.out.println("\nrepeat:");
        System.out.println("  \"ab\".repeat(3) = " + "ab".repeat(3));
        System.out.println("  \"-\".repeat(20) = " + "-".repeat(20));

        // lines() — splits by line terminators, returns Stream<String>
        // Java 8: Arrays.stream(multiline.split("\\R")) or split("\n")
        System.out.println("\nlines():");
        String multiline = "line one\nline two\nline three";
        List<String> lineList = multiline.lines().collect(Collectors.toList());
        lineList.forEach(l -> System.out.println("  " + l));

        // Practical: count non-blank lines
        long nonBlank = "line1\n\nline2\n   \nline3"
                .lines()
                .filter(l -> !l.isBlank())
                .count();
        System.out.println("\nNon-blank lines: " + nonBlank);
    }
}
