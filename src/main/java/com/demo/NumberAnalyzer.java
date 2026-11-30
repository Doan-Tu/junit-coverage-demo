package com.demo;

/**
 * Utility class for analyzing arrays of integers.
 */
public class NumberAnalyzer {

    /**
     * Sums all positive numbers in the given array and classifies the result.
     *
     * @param numbers array of integers (may be null or empty)
     * @return "EMPTY" if null or empty, "HIGH" if sum of positives &gt; 10, otherwise "LOW"
     */
    public static String classifyPositiveSum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return "EMPTY";
        }

        int sum = 0;
        for (int num : numbers) {
            if (num > 0) {
                sum += num;
            }
        }

        if (sum > 10) {
            return "HIGH";
        }
        return "LOW";
    }

    public static void main(String[] args) {
        int[][] samples = {
            null,
            {},
            {-3, 0, -1},
            {4, -2, 5},
            {6, 7, -1}
        };

        for (int i = 0; i < samples.length; i++) {
            String result = classifyPositiveSum(samples[i]);
            System.out.println("Sample " + (i + 1) + " -> " + result);
        }
    }
}
