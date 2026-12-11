
package com.prime;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PrimeCalculatorTest {

    PrimeCalculator calculator = new PrimeCalculator();

    @Test
    void testPrimeNumber() {
        assertTrue(calculator.isPrime(17));
    }

    @Test
    void testNonPrimeNumber() {
        assertFalse(calculator.isPrime(10));
    }

    @Test
    void testOneIsNotPrime() {
        assertFalse(calculator.isPrime(1));
    }

    @Test
    void testZeroIsNotPrime() {
        assertFalse(calculator.isPrime(0));
    }

    @Test
    void testNegativeNumberIsNotPrime() {
        assertFalse(calculator.isPrime(-7));
    }
}
