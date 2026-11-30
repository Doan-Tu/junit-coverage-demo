package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * JUnit 5 tests achieving 100% statement coverage for NumberAnalyzer.classifyPositiveSum.
 */
public class NumberAnalyzerStatementTest {

    @Test
    void testNullInputReturnsEmpty() {
        assertEquals("EMPTY", NumberAnalyzer.classifyPositiveSum(null));
    }

    @Test
    void testPositiveSumLow() {
        assertEquals("LOW", NumberAnalyzer.classifyPositiveSum(new int[]{3, 4}));
    }

    @Test
    void testPositiveSumHigh() {
        assertEquals("HIGH", NumberAnalyzer.classifyPositiveSum(new int[]{6, 7}));
    }
}
