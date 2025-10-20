package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Main {

    private static final char[] BASES = {'A', 'T', 'G', 'C'};


    public static void main(String[] args) {
        String sequence = "TACGTGCGCGCGAGCTATCTACTGACTTACGACTAGTGTAGCTGCATCATCGATCGA";
        System.out.println("Analyzing Sequence: " + sequence);
        System.out.println("Sequence Length: " + sequence.length() + "bp\n");

        // Analyze and print dinucleotides (n=2)
        analyzeAndPrintNmers(sequence, 2);

        System.out.println("\n---------------------------------------------------\n");

        // Analyze and print trinucleotides (n=3)
        analyzeAndPrintNmers(sequence, 3);
    }

    public static void analyzeAndPrintNmers(String sequence, int n) {
        if (sequence == null || sequence.length() < n) {
            System.out.println("Sequence is too short to find " + n + "-mers.");
            return;
        }

        // 1. Brute-force generate all possible combinations
        List<String> allPossibleNmers = generateAllCombinations(n);

        // Initialize a map to hold the counts of each n-mer, ensuring all possibilities are included.
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String nmer : allPossibleNmers) {
            counts.put(nmer, 0);
        }

        // 2. Count the occurrences of each n-mer in the actual sequence
        for (int i = 0; i <= sequence.length() - n; i++) {
            String sub = sequence.substring(i, i + n);
            counts.put(sub, counts.get(sub) + 1);
        }

        // 3. Calculate and show the percentage for each combination
        int totalPossiblePositions = sequence.length() - n + 1;
        System.out.println("--- " + n + "-mer (Trinucleotide) Analysis ---");
        System.out.println("Total possible positions in sequence: " + totalPossiblePositions + "\n");
        System.out.println(String.format("%-15s | %-10s | %-15s", "Combination", "Count", "Percentage (%)"));
        System.out.println("----------------+------------+-----------------");

        for (String nmer : allPossibleNmers) {
            int count = counts.get(nmer);
            double percentage = ((double) count / totalPossiblePositions) * 100.0;
            System.out.println(String.format("%-15s | %-10d | %-15.2f", nmer, count, percentage));
        }
    }

    private static List<String> generateAllCombinations(int n) {
        List<String> combinations = new ArrayList<>();
        generateCombinationsRecursive(n, "", combinations);
        Collections.sort(combinations);
        return combinations;
    }


    private static void generateCombinationsRecursive(int n, String prefix, List<String> combinations) {
        if (n == 0) {
            combinations.add(prefix);
            return;
        }

        for (char base : BASES) {
            generateCombinationsRecursive(n - 1, prefix + base, combinations);
        }
    }
}