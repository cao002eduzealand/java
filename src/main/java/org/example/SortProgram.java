package org.example;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class SortProgram {
    public static void main(String[] args) {
        System.out.println("=== Java: Sortering af 1.000.000 strings ===\n");

        String chars = "abcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        ArrayList<String> strings = new ArrayList<>(1_000_000);

        // --- Generering ---
        System.out.println("Genererer 1.000.000 tilfældige strings...");
        long genStart = System.nanoTime();
        for (int i = 0; i < 1_000_000; i++) {
            int len = 5 + random.nextInt(2);
            StringBuilder sb = new StringBuilder(len);
            for (int j = 0; j < len; j++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }
            strings.add(sb.toString());
        }
        long genTid = System.nanoTime() - genStart;
        System.out.printf("Generering færdig på: %.3f sekunder%n", genTid / 1e9);

        // --- Sortering ---
        System.out.println("\nSorterer...");
        long sortStart = System.nanoTime();
        Collections.sort(strings);
        long sortTid = System.nanoTime() - sortStart;
        System.out.printf("Sortering færdig på: %.3f sekunder%n", sortTid / 1e9);

        // --- Resultater ---
        System.out.println("\n=== Resultater ===");
        System.out.println("Første 5 strings: " + strings.subList(0, 5));
        System.out.println("Sidste 5 strings: " + strings.subList(strings.size() - 5, strings.size()));
        System.out.printf("Samlet tid: %.3f sekunder%n", (genTid + sortTid) / 1e9);
    }
}