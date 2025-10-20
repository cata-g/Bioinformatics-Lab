package org.example;

import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.style.Styler;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {


    public static String generateDnaSequence(int length) {
        if (length <= 0) {
            return "";
        }
        Random random = new Random();
        StringBuilder dna = new StringBuilder(length);
        char[] bases = {'A', 'T', 'G', 'C'};

        for (int i = 0; i < length; i++) {
            dna.append(bases[random.nextInt(bases.length)]); // Pick a random base
        }
        return dna.toString();
    }

    public static Map<Character, Double> calculateNucleotidePercentages(String sequence) {
        Map<Character, Double> percentages = new HashMap<>();
        if (sequence == null || sequence.isEmpty()) {
            System.err.println("Input sequence is null or empty for nucleotide calculation.");
            return percentages;
        }

        sequence = sequence.toUpperCase();
        int totalLength = sequence.length();
        int countA = 0;
        int countT = 0;
        int countG = 0;
        int countC = 0;

        for (char base : sequence.toCharArray()) {
            switch (base) {
                case 'A':
                    countA++;
                    break;
                case 'T':
                    countT++;
                    break;
                case 'G':
                    countG++;
                    break;
                case 'C':
                    countC++;
                    break;
                default:
                    System.err.println("Warning: Non-standard base found: " + base);
                    break;
            }
        }

        percentages.put('A', ((double) countA / totalLength) * 100.0);
        percentages.put('T', ((double) countT / totalLength) * 100.0);
        percentages.put('G', ((double) countG / totalLength) * 100.0);
        percentages.put('C', ((double) countC / totalLength) * 100.0);

        return percentages;
    }


    public static double calculateCGPercentage(String sequence) {
        if (sequence == null || sequence.length() < 2) {
            System.err.println("Sequence too short for CG dinucleotide calculation (length < 2).");
            return 0.0;
        }

        sequence = sequence.toUpperCase();
        int totalLength = sequence.length();
        int cgCount = 0;

        for (int i = 0; i < totalLength - 1; i++) {
            if (sequence.charAt(i) == 'C' && sequence.charAt(i + 1) == 'G') {
                cgCount++;
            }
        }
        int possibleDinucleotidePositions = totalLength - 1;
        return ((double) cgCount / possibleDinucleotidePositions) * 100.0;
    }

    public static void displayCGPlot(double cgPercentage, int sequenceLength) {
        CategoryChart chart = new CategoryChartBuilder()
                .width(400) // Width of the chart window/image
                .height(300) // Height of the chart window/image
                .title("CG Dinucleotide Content") // Chart title
                .xAxisTitle("Metric") // X-axis label
                .yAxisTitle("Percentage (%)") // Y-axis label
                .build();

        // --- Customize Chart ---
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNW); // Position of legend (not really needed here)
        chart.getStyler().setYAxisMin(0.0); // Start Y axis at 0
        chart.getStyler().setYAxisMax(100.0); // Set max Y axis to 100%

        // --- Add Series (the data) ---
        // We only have one category ("CG %") and one value (cgPercentage)
        chart.addSeries("CG Content",
                Arrays.asList("CG %"), // X-axis categories (just one)
                Arrays.asList(cgPercentage)); // Y-axis values (just one)

        // --- Display Chart in a Window ---
        new SwingWrapper<>(chart).displayChart();
        System.out.println("Displaying CG content plot in a new window...");

    }

    public static void main(String[] args) {
        // 1. Generate a DNA sequence of 200bp
        int sequenceLength = 200;
        String dnaSequence = generateDnaSequence(sequenceLength);

        System.out.println("Generated DNA Sequence (" + sequenceLength + "bp):");
        System.out.println(dnaSequence);
        System.out.println("------------------------------------");

        // 2. Compute nucleotide percentages
        Map<Character, Double> nucleotidePercentages = calculateNucleotidePercentages(dnaSequence);

        System.out.println("Nucleotide Percentages:");
        if (!nucleotidePercentages.isEmpty()) {
            System.out.printf("  A: %.2f%%\n", nucleotidePercentages.get('A'));
            System.out.printf("  T: %.2f%%\n", nucleotidePercentages.get('T'));
            System.out.printf("  G: %.2f%%\n", nucleotidePercentages.get('G'));
            System.out.printf("  C: %.2f%%\n", nucleotidePercentages.get('C'));
        } else {
            System.out.println("Could not calculate nucleotide percentages.");
        }
        System.out.println("------------------------------------");

        // 3. Compute CG dinucleotide percentage
        double cgPercentage = calculateCGPercentage(dnaSequence);
        System.out.printf("CG Dinucleotide Percentage: %.2f%%\n", cgPercentage);
        System.out.println("------------------------------------");

        System.out.println("Value for CG content plot (Y-axis): " + String.format("%.2f", cgPercentage));

        // 4. Display the CG content plot
        displayCGPlot(cgPercentage, sequenceLength);
    }
}