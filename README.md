# Java Calculator

A comprehensive calculator application built in Java with both console and GUI interfaces. This project demonstrates object-oriented programming principles, user interface design, and comprehensive testing.

## Features

### Basic Operations
- Addition (+)
- Subtraction (-)
- Multiplication (×)
- Division (÷)
- Modulo (%)

### Advanced Operations
- Power (x^y)
- Square Root (√)
- Percentage (%)
- Factorial (!)
- Absolute Value (|x|)

### Scientific Functions
- Trigonometric functions (sin, cos, tan)
- Logarithmic functions (ln, log10)
- Mathematical constants (π, e)
- Angle conversion (degrees ↔ radians)

## Project Structure

```
calculator/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── calculator/
│   │   │           ├── Calculator.java         # Core calculator logic
│   │   │           └── AdvancedCalculator.java # Complete GUI calculator
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/
│               └── calculator/
│                   └── CalculatorTest.java     # Test suite
├── pom.xml                                     # Maven configuration
└── README.md                                   # This file
```

## Requirements

- Java 11 or higher
- Maven 3.6 or higher (for building)

## Building the Project

### Using Maven

1. **Compile the project:**
   ```bash
   mvn compile
   ```

2. **Run tests:**
   ```bash
   mvn test
   ```

3. **Create executable JAR:**
   ```bash
   mvn package
   ```

4. **Create fat JAR with dependencies:**
   ```bash
   mvn assembly:single
   ```

## Running the Application

### Advanced Calculator (Recommended)
```bash
# Using Maven
mvn exec:java -Dexec.mainClass="com.calculator.AdvancedCalculator"

# Using JAR file
java -jar target/java-calculator-1.0.0-jar-with-dependencies.jar

# Direct execution
java -cp target/classes com.calculator.AdvancedCalculator
```

## Usage

### Advanced Calculator
The calculator provides a modern, user-friendly interface with:
- **Basic Operations**: Number buttons (0-9), Operation buttons (+, -, ×, ÷)
- **Scientific Functions**: sin, cos, tan, ln, log, √, x², x^y, 1/x, !, π, e
- **Full Expression Display**: Shows complete operations like "2 + 3 = 5"
- **Keyboard Support**: All operations via keyboard shortcuts
- **Toggle Mode**: Show/hide scientific functions
- **Clear Functions**: C (clear all), CE (clear entry), Backspace
- **Error Handling**: Graceful error messages

## Testing

The project includes comprehensive unit tests covering:
- All mathematical operations
- Edge cases and error conditions
- Input validation
- Boundary conditions

Run tests with:
```bash
mvn test
```

## Error Handling

The calculator includes robust error handling for:
- Division by zero
- Square root of negative numbers
- Logarithm of non-positive numbers
- Factorial of negative numbers
- Invalid input validation

## Design Patterns

This project demonstrates several design patterns:
- **Single Responsibility Principle**: Each class has a specific purpose
- **Separation of Concerns**: UI logic separated from calculation logic
- **Strategy Pattern**: Different calculation strategies for different operations
- **Observer Pattern**: GUI event handling

## Future Enhancements

Potential improvements could include:
- Memory functions (M+, M-, MR, MC)
- History of calculations
- Customizable themes
- Keyboard shortcuts
- Additional scientific functions
- Unit conversions
- Graphing capabilities

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is open source and available under the MIT License.

## Author

Created as a demonstration of Java programming skills and software engineering best practices.

