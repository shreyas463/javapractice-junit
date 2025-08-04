package com.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddition() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testSubtraction() {
        assertEquals(2, calculator.sub(5, 3));
    }

    @Test
    void testMultiplication() {
        assertEquals(15, calculator.mul(5, 3));
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.div(6, 3));
    }

    @Test
    void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.div(10, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
