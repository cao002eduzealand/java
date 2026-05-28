package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SearchProgram {
    private static final String FILNAVN = "test.txt";

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Java: String Søgning ===");
            System.out.println("1. Kør program");
            System.out.println("2. Slet tekstfil");
            System.out.println("3. Afslut");
            System.out.print("Vælg: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> kørProgram();
                case "2" -> sletFil();
                case "3" -> {
                    System.out.println("Afslutter...");
                    return;
                }
                default -> System.out.println("Ugyldigt valg, prøv igen.");
            }
        }
    }

    private static void kørProgram() throws IOException {
        if (Files.exists(Paths.get(FILNAVN))) {
            System.out.println("Fejl: '" + FILNAVN + "' eksisterer allerede. Slet den først med valg 2.");
            return;
        }

        // --- Generering ---
        System.out.println("\nGenererer 10.000.000 tilfældige strings...");
        String chars = "abcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        List<String> strings = new ArrayList<>(10_000_000);

        for (int i = 0; i < 10_000_000; i++) {
            int len = 5 + random.nextInt(2);
            StringBuilder sb = new StringBuilder(len);
            for (int j = 0; j < len; j++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }
            strings.add(sb.toString());
        }

        // --- Skriv til fil ---
        System.out.println("Skriver til '" + FILNAVN + "'...");
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FILNAVN))) {
            for (String s : strings) {
                writer.write(s);
                writer.newLine();
            }
        }

        long filStørrelse = Files.size(Paths.get(FILNAVN));
        double filStørrelseMB = filStørrelse / 1_048_576.0;

        // --- Søgning ---
        System.out.println("Søger efter 'java'...");
        long start = System.nanoTime();
        long antal = strings.stream().filter(s -> s.contains("java")).count();
        long tid = System.nanoTime() - start;

        // --- Resultater ---
        System.out.println("\n=== Resultater ===");
        System.out.printf("Filstørrelse:         %.2f MB%n", filStørrelseMB);
        System.out.println("Antal fund af 'java':   " + antal);
        System.out.printf("Søgetid:              %.3f sekunder%n", tid / 1e9);
    }

    private static void sletFil() throws IOException {
        Path path = Paths.get(FILNAVN);
        if (Files.exists(path)) {
            Files.delete(path);
            System.out.println("'" + FILNAVN + "' er slettet.");
        } else {
            System.out.println("'" + FILNAVN + "' eksisterer ikke.");
        }
    }
}