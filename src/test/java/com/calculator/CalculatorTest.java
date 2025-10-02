package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for the Calculator class.
 * Tests all mathematical operations including edge cases and error conditions.
 */
@DisplayName("Calculator Tests")
public class CalculatorTest {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    @DisplayName("Basic Addition")
    void testAddition() {
        assertEquals(5.0, calculator.add(2.0, 3.0), 0.001);
        assertEquals(0.0, calculator.add(-2.0, 2.0), 0.001);
        assertEquals(-5.0, calculator.add(-2.0, -3.0), 0.001);
    }
    
    @Test
    @DisplayName("Basic Subtraction")
    void testSubtraction() {
        assertEquals(1.0, calculator.subtract(3.0, 2.0), 0.001);
        assertEquals(-1.0, calculator.subtract(2.0, 3.0), 0.001);
        assertEquals(0.0, calculator.subtract(2.0, 2.0), 0.001);
    }
    
    @Test
    @DisplayName("Basic Multiplication")
    void testMultiplication() {
        assertEquals(6.0, calculator.multiply(2.0, 3.0), 0.001);
        assertEquals(-6.0, calculator.multiply(-2.0, 3.0), 0.001);
        assertEquals(0.0, calculator.multiply(0.0, 5.0), 0.001);
    }
    
    @Test
    @DisplayName("Basic Division")
    void testDivision() {
        assertEquals(2.0, calculator.divide(6.0, 3.0), 0.001);
        assertEquals(-2.0, calculator.divide(-6.0, 3.0), 0.001);
        assertEquals(0.5, calculator.divide(1.0, 2.0), 0.001);
    }
    
    @Test
    @DisplayName("Division by Zero")
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(5.0, 0.0);
        });
    }
    
    @Test
    @DisplayName("Power Operation")
    void testPower() {
        assertEquals(8.0, calculator.power(2.0, 3.0), 0.001);
        assertEquals(1.0, calculator.power(5.0, 0.0), 0.001);
        assertEquals(0.25, calculator.power(2.0, -2.0), 0.001);
    }
    
    @Test
    @DisplayName("Square Root")
    void testSquareRoot() {
        assertEquals(3.0, calculator.squareRoot(9.0), 0.001);
        assertEquals(0.0, calculator.squareRoot(0.0), 0.001);
        assertEquals(1.414, calculator.squareRoot(2.0), 0.001);
    }
    
    @Test
    @DisplayName("Square Root of Negative Number")
    void testSquareRootNegative() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.squareRoot(-1.0);
        });
    }
    
    @Test
    @DisplayName("Percentage Calculation")
    void testPercentage() {
        assertEquals(20.0, calculator.percentage(100.0, 20.0), 0.001);
        assertEquals(0.0, calculator.percentage(100.0, 0.0), 0.001);
        assertEquals(50.0, calculator.percentage(200.0, 25.0), 0.001);
    }
    
    @Test
    @DisplayName("Factorial")
    void testFactorial() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
        assertEquals(6, calculator.factorial(3));
        assertEquals(24, calculator.factorial(4));
        assertEquals(120, calculator.factorial(5));
    }
    
    @Test
    @DisplayName("Factorial of Negative Number")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.factorial(-1);
        });
    }
    
    @Test
    @DisplayName("Factorial of Large Number")
    void testFactorialLarge() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.factorial(21);
        });
    }
    
    @Test
    @DisplayName("Absolute Value")
    void testAbsolute() {
        assertEquals(5.0, calculator.absolute(5.0), 0.001);
        assertEquals(5.0, calculator.absolute(-5.0), 0.001);
        assertEquals(0.0, calculator.absolute(0.0), 0.001);
    }
    
    @Test
    @DisplayName("Modulo Operation")
    void testModulo() {
        assertEquals(1.0, calculator.modulo(5.0, 2.0), 0.001);
        assertEquals(0.0, calculator.modulo(6.0, 2.0), 0.001);
        assertEquals(2.0, calculator.modulo(7.0, 5.0), 0.001);
    }
    
    @Test
    @DisplayName("Modulo with Zero Divisor")
    void testModuloZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.modulo(5.0, 0.0);
        });
    }
    
    @Test
    @DisplayName("Trigonometric Functions")
    void testTrigonometric() {
        double angle = Math.PI / 4; // 45 degrees
        assertEquals(0.707, calculator.sin(angle), 0.001);
        assertEquals(0.707, calculator.cos(angle), 0.001);
        assertEquals(1.0, calculator.tan(angle), 0.001);
    }
    
    @Test
    @DisplayName("Degree to Radian Conversion")
    void testDegreesToRadians() {
        assertEquals(Math.PI, calculator.degreesToRadians(180.0), 0.001);
        assertEquals(Math.PI / 2, calculator.degreesToRadians(90.0), 0.001);
        assertEquals(0.0, calculator.degreesToRadians(0.0), 0.001);
    }
    
    @Test
    @DisplayName("Radian to Degree Conversion")
    void testRadiansToDegrees() {
        assertEquals(180.0, calculator.radiansToDegrees(Math.PI), 0.001);
        assertEquals(90.0, calculator.radiansToDegrees(Math.PI / 2), 0.001);
        assertEquals(0.0, calculator.radiansToDegrees(0.0), 0.001);
    }
    
    @Test
    @DisplayName("Natural Logarithm")
    void testNaturalLog() {
        assertEquals(0.0, calculator.ln(1.0), 0.001);
        assertEquals(1.0, calculator.ln(Math.E), 0.001);
    }
    
    @Test
    @DisplayName("Natural Logarithm of Non-Positive Number")
    void testNaturalLogNonPositive() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.ln(0.0);
        });
        
        assertThrows(ArithmeticException.class, () -> {
            calculator.ln(-1.0);
        });
    }
    
    @Test
    @DisplayName("Logarithm Base 10")
    void testLog10() {
        assertEquals(0.0, calculator.log10(1.0), 0.001);
        assertEquals(1.0, calculator.log10(10.0), 0.001);
        assertEquals(2.0, calculator.log10(100.0), 0.001);
    }
    
    @Test
    @DisplayName("Logarithm Base 10 of Non-Positive Number")
    void testLog10NonPositive() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.log10(0.0);
        });
        
        assertThrows(ArithmeticException.class, () -> {
            calculator.log10(-1.0);
        });
    }
    
    @Test
    @DisplayName("Edge Cases - Very Large Numbers")
    void testLargeNumbers() {
        double largeNumber = 1e10;
        assertEquals(largeNumber * 2, calculator.add(largeNumber, largeNumber), 0.001);
        assertEquals(0.0, calculator.subtract(largeNumber, largeNumber), 0.001);
    }
    
    @Test
    @DisplayName("Edge Cases - Very Small Numbers")
    void testSmallNumbers() {
        double smallNumber = 1e-10;
        assertEquals(smallNumber * 2, calculator.add(smallNumber, smallNumber), 0.001);
        assertEquals(0.0, calculator.subtract(smallNumber, smallNumber), 0.001);
    }
}

