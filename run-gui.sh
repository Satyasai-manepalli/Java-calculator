#!/bin/bash

# Java Calculator - Advanced Calculator Launcher Script
# This script compiles and runs the advanced calculator

echo "=== Java Advanced Calculator ==="
echo "Compiling calculator application..."

# Compile the Java files
javac -d target/classes -cp src/main/java src/main/java/com/calculator/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Starting Advanced Calculator..."
    echo ""
    
    # Run the advanced calculator
    java -cp target/classes com.calculator.AdvancedCalculator
else
    echo "Compilation failed. Please check for errors."
    exit 1
fi

