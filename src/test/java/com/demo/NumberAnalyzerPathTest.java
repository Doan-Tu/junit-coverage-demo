package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * JUnit 5 tests covering all feasible execution paths in NumberAnalyzer.classifyPositiveSum.
 */
public class NumberAnalyzerPathTest {

    @Test
    void testPathNullArray() {
        assertEquals("EMPTY", NumberAnalyzer.classifyPositiveSum(null));
    }

    @Test
    void testPathEmptyArray() {
        assertEquals("EMPTY", NumberAnalyzer.classifyPositiveSum(new int[]{}));
    }

    @Test
    void testPathSingleNonPositiveLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{-5}));
    }

    @Test
    void testPathSinglePositiveLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{5}));
    }

    @Test
    void testPathSinglePositiveHigh() {
        assertEquals("HIGH", NumberAnalyzer.classifyPositiveSum(new int[]{15}));
    }

    @Test
    void testPathMultipleAllNonPositiveLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{-2, 0, -1}));
    }

    @Test
    void testPathMultipleMixedLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{-2, 4, 0, 5}));
    }

    @Test
    void testPathMultipleMixedHigh() {
        assertEquals("HIGH", NumberAnalyzer.classifyPositiveSum(new int[]{-2, 6, 0, 7}));
    }

    @Test
    void testPathMultipleAllPositiveLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{3, 4}));
    }

    @Test
    void testPathMultipleAllPositiveHigh() {
        assertEquals("HIGH", NumberAnalyzer.classifyPositiveSum(new int[]{6, 7}));
    }
}
