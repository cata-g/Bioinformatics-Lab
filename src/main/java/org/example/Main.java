package org.example;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static List<String> generateSamples(String sourceSequence, int numSamples, int minLength, int maxLength) {
        List<String> samples = new ArrayList<>();
        Random random = new Random();
        int sourceLength = sourceSequence.length();

        if (sourceSequence == null || sourceLength == 0) {
            System.err.println("Source sequence is empty!");
            return samples;
        }

        if (maxLength > sourceLength) {
            System.err.println("Warning: Max sample length is greater than source length. Clamping to source length.");
            maxLength = sourceLength;
        }

        if (minLength > maxLength) {
            System.err.println("Error: Min length is greater than max length.");
            return samples;
        }

        for (int i = 0; i < numSamples; i++) {
            int sampleLength = ThreadLocalRandom.current().nextInt(minLength, maxLength + 1);

            int maxStartIndex = sourceLength - sampleLength;
            if (maxStartIndex < 0) maxStartIndex = 0;

            int startIndex = random.nextInt(maxStartIndex + 1);

            String sample = sourceSequence.substring(startIndex, startIndex + sampleLength);
            samples.add(sample);
        }

        return samples;
    }

    public static void main(String[] args) {

        String ncbiSequence =
                "AGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCT" +
                        "AGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCT" +
                        "AGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "GCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCT" +
                        "AGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCTAGCT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "TGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCATGCAT" +
                        "GATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGAT" +
                        "GATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGAT" +
                        "GATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGATCGAT";

        int numSamples = 2000;
        int minLength = 100;
        int maxLength = 150;

        List<String> samples = generateSamples(ncbiSequence, numSamples, minLength, maxLength);

        System.out.println("--- Sequence Assembly Simulation ---");
        System.out.println("Original Sequence Length: " + ncbiSequence.length() + " bp");
        System.out.println("Generated " + samples.size() + " random samples.");
        System.out.println("Sample length range: " + minLength + "-" + maxLength + " bp\n");

        System.out.println("First 5 (of " + samples.size() + ") generated samples:");
        for (int i = 0; i < 5 && i < samples.size(); i++) {
            System.out.println((i+1) + ": ..." + samples.get(i) + "...");
        }

        System.out.println("\nSuccessfully generated and stored " + samples.size() + " samples in an array (List).");

        System.out.println("\n--- Main Problem with Rebuilding ---");
        System.out.println("The main problem with rebuilding (assembling) the sequence from these random samples is AMBIGUITY caused by REPETITIVE SEQUENCES.");
        System.out.println("\nThe original sequence has repeating elements (e.g., 'TGCATGC...'). Our samples (100-150 bp) are shorter than these repeats (210 bp).");
        System.out.println("Therefore, when the assembly algorithm finds a sample from within a repeat, it cannot know which copy of the repeat it belongs to.");
        System.out.println("This creates 'forks' in the assembly path, making it impossible to reconstruct the single correct original sequence.");
    }
}