package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void givenCalculator_whenSetUp_thenNewInstanceCreated() {
        calculator = new Calculator();
    }

    // --- add ---

    @Test
    void givenTwoPositiveNumbers_whenAdd_thenReturnsCorrectSum() {
        double result = calculator.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    void givenPositiveAndNegativeNumber_whenAdd_thenReturnsCorrectSum() {
        double result = calculator.add(10, -4);
        assertEquals(6, result);
    }

    @Test
    void givenTwoZeros_whenAdd_thenReturnsZero() {
        double result = calculator.add(0, 0);
        assertEquals(0, result);
    }

    // --- subtract ---

    @Test
    void givenTwoPositiveNumbers_whenSubtract_thenReturnsCorrectDifference() {
        double result = calculator.subtract(10, 3);
        assertEquals(7, result);
    }

    @Test
    void givenSameNumbers_whenSubtract_thenReturnsZero() {
        double result = calculator.subtract(5, 5);
        assertEquals(0, result);
    }

    @Test
    void givenSmallerMinuendThanSubtrahend_whenSubtract_thenReturnsNegativeResult() {
        double result = calculator.subtract(3, 10);
        assertEquals(-7, result);
    }

    // --- multiply ---

    @Test
    void givenTwoPositiveNumbers_whenMultiply_thenReturnsCorrectProduct() {
        double result = calculator.multiply(4, 5);
        assertEquals(20, result);
    }

    @Test
    void givenNumberAndZero_whenMultiply_thenReturnsZero() {
        double result = calculator.multiply(7, 0);
        assertEquals(0, result);
    }

    @Test
    void givenTwoNegativeNumbers_whenMultiply_thenReturnsPositiveProduct() {
        double result = calculator.multiply(-3, -4);
        assertEquals(12, result);
    }

    // --- divide ---

    @Test
    void givenTwoPositiveNumbers_whenDivide_thenReturnsCorrectQuotient() {
        double result = calculator.divide(10, 2);
        assertEquals(5, result);
    }

    @Test
    void givenNonDivisibleNumbers_whenDivide_thenReturnsCorrectDecimal() {
        double result = calculator.divide(7, 2);
        assertEquals(3.5, result);
    }

    @Test
    void givenDivisorIsZero_whenDivide_thenThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
}
