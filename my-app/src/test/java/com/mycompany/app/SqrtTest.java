package com.mycompany.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SqrtTest {
    private static final double DELTA = 1e-6;

    @Test
    public void testAverage_TwoPositiveNumbers() {
        Sqrt sqrt = new Sqrt(4.0);
        assertEquals(3.0, sqrt.average(2.0, 4.0), DELTA);
    }

    @Test
    public void testAverage_NegativeNumbers() {
        Sqrt sqrt = new Sqrt(4.0);
        assertEquals(-3.0, sqrt.average(-2.0, -4.0), DELTA);
    }

    @Test
    public void testAverage_ZeroAndPositive() {
        Sqrt sqrt = new Sqrt(4.0);
        assertEquals(2.0, sqrt.average(0.0, 4.0), DELTA);
    }

    @Test
    public void testGood_AccurateGuess() {
        Sqrt sqrt = new Sqrt(4.0);
        assertTrue(sqrt.good(2.0, 4.0));
    }

    @Test
    public void testGood_InaccurateGuess() {
        Sqrt sqrt = new Sqrt(4.0);
        assertFalse(sqrt.good(1.0, 4.0));
    }

    @Test
    public void testImprove_InitialGuess() {
        Sqrt sqrt = new Sqrt(4.0);
        assertEquals(2.5, sqrt.improve(1.0, 4.0), DELTA);
    }

    @Test
    public void testImprove_SecondIteration() {
        Sqrt sqrt = new Sqrt(4.0);
        double improved = sqrt.improve(2.0, 4.0);
        assertEquals(2.0, improved, DELTA);
    }

    @Test
    public void testIter_ConvergesToSqrt() {
        Sqrt sqrt = new Sqrt(4.0);
        double result = sqrt.iter(1.0, 4.0);
        assertEquals(2.0, result, DELTA);
    }

    @Test
    public void testCalc_SqrtOf4() {
        Sqrt sqrt = new Sqrt(4.0);
        assertEquals(2.0, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf2() {
        Sqrt sqrt = new Sqrt(2.0);
        assertEquals(1.41421356, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf9() {
        Sqrt sqrt = new Sqrt(9.0);
        assertEquals(3.0, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf1() {
        Sqrt sqrt = new Sqrt(1.0);
        assertEquals(1.0, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf0_25() {
        Sqrt sqrt = new Sqrt(0.25);
        assertEquals(0.5, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf16() {
        Sqrt sqrt = new Sqrt(16.0);
        assertEquals(4.0, sqrt.calc(), DELTA);
    }

    @Test
    public void testCalc_SqrtOf0_NearZero() {
        Sqrt sqrt = new Sqrt(0.0001);
        assertEquals(0.01, sqrt.calc(), 1e-4);
    }
}
