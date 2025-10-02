package com.calculator;

/**
 * A comprehensive calculator class that provides basic and advanced mathematical operations.
 * This class handles arithmetic operations, scientific calculations, and input validation.
 */
public class Calculator {
    
    /**
     * Adds two numbers
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Subtracts second number from first number
     * @param a first number
     * @param b second number
     * @return difference of a and b
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Divides first number by second number
     * @param a dividend
     * @param b divisor
     * @return quotient of a and b
     * @throws ArithmeticException if divisor is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    
    /**
     * Calculates the power of a number
     * @param base the base number
     * @param exponent the exponent
     * @return base raised to the power of exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Calculates the square root of a number
     * @param number the number
     * @return square root of the number
     * @throws ArithmeticException if number is negative
     */
    public double squareRoot(double number) {
        if (number < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(number);
    }
    
    /**
     * Calculates percentage
     * @param value the value
     * @param percentage the percentage
     * @return percentage of the value
     */
    public double percentage(double value, double percentage) {
        return (value * percentage) / 100;
    }
    
    /**
     * Calculates factorial of a number
     * @param n the number
     * @return factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        if (n > 20) {
            throw new IllegalArgumentException("Factorial result too large for long data type");
        }
        
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    /**
     * Calculates the absolute value of a number
     * @param number the number
     * @return absolute value of the number
     */
    public double absolute(double number) {
        return Math.abs(number);
    }
    
    /**
     * Calculates the remainder of division
     * @param dividend the dividend
     * @param divisor the divisor
     * @return remainder of dividend divided by divisor
     * @throws ArithmeticException if divisor is zero
     */
    public double modulo(double dividend, double divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Cannot calculate modulo with zero divisor");
        }
        return dividend % divisor;
    }
    
    /**
     * Calculates sine of an angle in radians
     * @param angle angle in radians
     * @return sine of the angle
     */
    public double sin(double angle) {
        return Math.sin(angle);
    }
    
    /**
     * Calculates cosine of an angle in radians
     * @param angle angle in radians
     * @return cosine of the angle
     */
    public double cos(double angle) {
        return Math.cos(angle);
    }
    
    /**
     * Calculates tangent of an angle in radians
     * @param angle angle in radians
     * @return tangent of the angle
     */
    public double tan(double angle) {
        return Math.tan(angle);
    }
    
    /**
     * Converts degrees to radians
     * @param degrees angle in degrees
     * @return angle in radians
     */
    public double degreesToRadians(double degrees) {
        return Math.toRadians(degrees);
    }
    
    /**
     * Converts radians to degrees
     * @param radians angle in radians
     * @return angle in degrees
     */
    public double radiansToDegrees(double radians) {
        return Math.toDegrees(radians);
    }
    
    /**
     * Calculates natural logarithm
     * @param number the number
     * @return natural logarithm of the number
     * @throws ArithmeticException if number is negative or zero
     */
    public double ln(double number) {
        if (number <= 0) {
            throw new ArithmeticException("Natural logarithm is not defined for non-positive numbers");
        }
        return Math.log(number);
    }
    
    /**
     * Calculates logarithm base 10
     * @param number the number
     * @return logarithm base 10 of the number
     * @throws ArithmeticException if number is negative or zero
     */
    public double log10(double number) {
        if (number <= 0) {
            throw new ArithmeticException("Logarithm base 10 is not defined for non-positive numbers");
        }
        return Math.log10(number);
    }
}

