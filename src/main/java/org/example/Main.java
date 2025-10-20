package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Use a Scanner to get input from the user in the console
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the DNA sequence (e.g., ATGCATGC):");
        String dnaSequence = scanner.nextLine();
        scanner.close();

        System.out.println("\n--- Calculating Melting Temperature (Tm) for: " + dnaSequence + " ---\n");

        if (dnaSequence == null || dnaSequence.isEmpty()) {
            System.err.println("Error: The provided DNA sequence is empty.");
            return;
        }

        // --- Calculation using the Basic Formula ---
        double tmBasic = calculateTmBasic(dnaSequence);
        System.out.println("Method 1: Basic Formula");
        System.out.println("Formula: Tm = 4 * (G + C) + 2 * (A + T)");
        System.out.printf("Result: %.2f °C\n\n", tmBasic);

        // --- Calculation using the Salt-Adjusted Formula ---
        // We will assume a standard sodium concentration of 0.1 M for this calculation.
        double sodiumConcentration = 0.1;
        double tmSaltAdjusted = calculateTmSaltAdjusted(dnaSequence, sodiumConcentration);
        System.out.println("Method 2: Salt-Adjusted Formula");
        System.out.println("Formula: Tm = 81.5 + 16.6 * (log10([Na+])) + 0.41 * (%GC) - 600 / length");
        System.out.println("(Assuming [Na+] = " + sodiumConcentration + " M)");
        System.out.printf("Result: %.2f °C\n", tmSaltAdjusted);
    }


    public static double calculateTmBasic(String sequence) {
        // Ensure case-insensitivity by converting the sequence to uppercase
        sequence = sequence.toUpperCase();

        int countA = 0;
        int countT = 0;
        int countG = 0;
        int countC = 0;

        // Iterate through the sequence and count each base
        for (char base : sequence.toCharArray()) {
            switch (base) {
                case 'A': countA++; break;
                case 'T': countT++; break;
                case 'G': countG++; break;
                case 'C': countC++; break;
                default:
                    // Optionally ignore non-standard bases
                    System.err.println("Warning: Non-standard base '" + base + "' found and ignored in basic calculation.");
                    break;
            }
        }

        // Apply the formula
        return (double) (4 * (countG + countC) + 2 * (countA + countT));
    }

    public static double calculateTmSaltAdjusted(String sequence, double sodiumConcentration) {
        // Ensure case-insensitivity
        sequence = sequence.toUpperCase();
        int length = 0;
        int gcCount = 0;

        // Iterate through the sequence to count G/C bases and valid length
        for (char base : sequence.toCharArray()) {
            if (base == 'A' || base == 'T' || base == 'G' || base == 'C') {
                length++;
                if (base == 'G' || base == 'C') {
                    gcCount++;
                }
            } else {
                System.err.println("Warning: Non-standard base '" + base + "' found and ignored in salt-adjusted calculation.");
            }
        }

        if (length == 0) {
            return 0.0; // Avoid division by zero if sequence is empty or contains no valid bases
        }

        // Calculate the GC percentage
        double gcPercentage = ((double) gcCount / length) * 100.0;

        // Apply the formula
        return 81.5
                + (16.6 * Math.log10(sodiumConcentration))
                + (0.41 * gcPercentage)
                - (600.0 / length);
    }
}
