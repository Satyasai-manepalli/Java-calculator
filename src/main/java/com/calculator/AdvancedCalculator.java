package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Advanced calculator with all operations - optimized and clean code.
 * Includes basic, advanced, and scientific functions with full expression display.
 */
public class AdvancedCalculator extends JFrame implements ActionListener, KeyListener {
    private Calculator calculator;
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private String fullExpression = "";
    private boolean isScientificMode = false;
    
    // UI Constants - Optimized color scheme
    private static final Color BACKGROUND = new Color(45, 45, 45);
    private static final Color DISPLAY_BG = new Color(30, 30, 30);
    private static final Color BUTTON_NUMBER = new Color(60, 60, 60);
    private static final Color BUTTON_OPERATOR = new Color(255, 140, 0);
    private static final Color BUTTON_FUNCTION = new Color(100, 100, 100);
    private static final Color BUTTON_CLEAR = new Color(220, 20, 60);
    private static final Color TEXT_COLOR = Color.WHITE;
    
    public AdvancedCalculator() {
        this.calculator = new Calculator();
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Advanced Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        // Create display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(DISPLAY_BG);
        display.setForeground(TEXT_COLOR);
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        display.addKeyListener(this);
        display.setFocusable(true);
        
        // Create main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BACKGROUND);
        
        // Basic calculator panel
        JPanel basicPanel = createBasicPanel();
        
        // Scientific functions panel
        JPanel scientificPanel = createScientificPanel();
        
        // Toggle button for scientific mode - Enhanced styling with black background
        JButton toggleMode = new JButton("Scientific Mode");
        toggleMode.setBackground(new Color(0, 0, 0)); // Pure black background
        toggleMode.setForeground(new Color(255, 255, 255)); // Pure white text
        toggleMode.setFont(new Font("Arial", Font.BOLD, 14));
        toggleMode.setFocusPainted(false);
        toggleMode.setBorderPainted(false);
        toggleMode.setOpaque(true); // Ensure the background is painted
        toggleMode.setPreferredSize(new Dimension(150, 40));
        toggleMode.addActionListener(e -> toggleScientificMode(scientificPanel));
        
        contentPanel.add(basicPanel);
        contentPanel.add(scientificPanel);
        
        add(display, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        add(toggleMode, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JPanel createBasicPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 4, 3, 3));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        String[] buttons = {
            "C", "CE", "⌫", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };
        
        for (String text : buttons) {
            panel.add(createButton(text));
        }
        
        return panel;
    }
    
    private JPanel createScientificPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 6, 3, 3));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.setVisible(false); // Start hidden
        
        String[] scientificButtons = {
            "sin", "cos", "tan", "ln", "log", "√",
            "x²", "x^y", "1/x", "!", "π", "e"
        };
        
        for (String text : scientificButtons) {
            panel.add(createButton(text));
        }
        
        return panel;
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(70, 50));
        
        // Set colors based on button type - Optimized
        if (text.matches("[0-9.]")) {
            button.setBackground(BUTTON_NUMBER);
        } else if (text.matches("[+\\-×÷=]")) {
            button.setBackground(BUTTON_OPERATOR);
        } else if (text.matches("[C|CE|⌫]")) {
            button.setBackground(BUTTON_CLEAR);
        } else {
            button.setBackground(BUTTON_FUNCTION);
        }
        
        button.addActionListener(this);
        return button;
    }
    
    private void toggleScientificMode(JPanel scientificPanel) {
        isScientificMode = !isScientificMode;
        scientificPanel.setVisible(isScientificMode);
        
        // Update button text and color for better visual feedback
        JButton toggleButton = (JButton) getContentPane().getComponent(2);
        if (isScientificMode) {
            toggleButton.setText("Hide Scientific");
            toggleButton.setBackground(new Color(0, 0, 0)); // Pure black background
            toggleButton.setForeground(new Color(255, 255, 255)); // Pure white text
        } else {
            toggleButton.setText("Scientific Mode");
            toggleButton.setBackground(new Color(0, 0, 0)); // Pure black background
            toggleButton.setForeground(new Color(255, 255, 255)); // Pure white text
        }
        toggleButton.setOpaque(true); // Ensure the background is painted
        
        pack();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        try {
            if (command.matches("[0-9]")) {
                handleNumber(command);
            } else if (command.equals(".")) {
                handleDecimal();
            } else if (command.matches("[+\\-×÷]")) {
                handleOperator(command);
            } else if (command.equals("=")) {
                handleEquals();
            } else if (command.equals("C")) {
                handleClear();
            } else if (command.equals("CE")) {
                handleClearEntry();
            } else if (command.equals("⌫")) {
                handleBackspace();
            } else if (command.equals("±")) {
                handleSignChange();
            } else {
                handleScientificFunction(command);
            }
        } catch (Exception ex) {
            display.setText("Error: " + ex.getMessage());
            resetCalculator();
        }
    }
    
    private void handleNumber(String number) {
        if (currentInput.isEmpty() || fullExpression.contains("=")) {
            currentInput = number;
            if (fullExpression.contains("=")) {
                fullExpression = "";
            }
        } else {
            currentInput += number;
        }
        updateDisplay();
    }
    
    private void handleDecimal() {
        if (currentInput.isEmpty()) {
            currentInput = "0.";
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        updateDisplay();
    }
    
    private void handleOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            fullExpression = formatResult(firstNumber) + " " + op + " ";
            currentInput = "";
        }
        updateDisplay();
    }
    
    private void handleEquals() {
        if (!currentInput.isEmpty() && !operator.isEmpty()) {
            double secondNumber = Double.parseDouble(currentInput);
            double result = calculate(firstNumber, secondNumber, operator);
            
            String completeOperation = fullExpression + formatResult(secondNumber) + " = " + formatResult(result);
            display.setText(completeOperation);
            
            currentInput = formatResult(result);
            fullExpression = "";
            operator = "";
        }
    }
    
    private void handleScientificFunction(String function) {
        if (currentInput.isEmpty()) {
            currentInput = "0";
        }
        
        double number = Double.parseDouble(currentInput);
        double result = 0;
        
        switch (function) {
            case "sin":
                result = calculator.sin(calculator.degreesToRadians(number));
                break;
            case "cos":
                result = calculator.cos(calculator.degreesToRadians(number));
                break;
            case "tan":
                result = calculator.tan(calculator.degreesToRadians(number));
                break;
            case "ln":
                result = calculator.ln(number);
                break;
            case "log":
                result = calculator.log10(number);
                break;
            case "√":
                result = calculator.squareRoot(number);
                break;
            case "x²":
                result = calculator.power(number, 2);
                break;
            case "x^y":
                if (operator.isEmpty()) {
                    operator = "^";
                    firstNumber = number;
                    fullExpression = number + " ^ ";
                    currentInput = "";
                    updateDisplay();
                    return;
                }
                break;
            case "1/x":
                result = calculator.divide(1, number);
                break;
            case "!":
                result = calculator.factorial((int) number);
                break;
            case "π":
                result = Math.PI;
                break;
            case "e":
                result = Math.E;
                break;
        }
        
        if (function.equals("x^y") && !operator.isEmpty()) {
            if (operator.equals("^")) {
                result = calculator.power(firstNumber, number);
                operator = "";
            }
        }
        
        display.setText(formatResult(result));
        currentInput = formatResult(result);
        fullExpression = "";
    }
    
    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return calculator.add(a, b);
            case "-": return calculator.subtract(a, b);
            case "×": return calculator.multiply(a, b);
            case "÷": return calculator.divide(a, b);
            case "^": return calculator.power(a, b);
            default: return b;
        }
    }
    
    private void handleClear() {
        resetCalculator();
        display.setText("0");
    }
    
    private void handleClearEntry() {
        currentInput = "";
        updateDisplay();
    }
    
    private void handleBackspace() {
        if (!currentInput.isEmpty()) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            updateDisplay();
        }
    }
    
    private void handleSignChange() {
        if (!currentInput.isEmpty()) {
            double number = Double.parseDouble(currentInput);
            currentInput = String.valueOf(-number);
            updateDisplay();
        }
    }
    
    private void resetCalculator() {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        fullExpression = "";
    }
    
    private void updateDisplay() {
        if (!fullExpression.isEmpty() && !currentInput.isEmpty()) {
            // Show complete operation: "2 + 3"
            display.setText(fullExpression + currentInput);
        } else if (!currentInput.isEmpty()) {
            // Show current number being typed
            display.setText(currentInput);
        } else if (!fullExpression.isEmpty()) {
            // Show operation with first number: "2 + "
            display.setText(fullExpression);
        } else {
            display.setText("0");
        }
    }
    
    private String formatResult(double result) {
        if (Double.isNaN(result) || Double.isInfinite(result)) {
            return "Error";
        }
        
        // Check if the number is a whole number (within floating point precision)
        if (Math.abs(result - Math.round(result)) < 1e-10) {
            return String.valueOf((long) Math.round(result));
        } else {
            // For decimal numbers, remove trailing zeros
            String formatted = String.valueOf(result);
            if (formatted.contains(".")) {
                // Remove trailing zeros and decimal point if not needed
                formatted = formatted.replaceAll("0+$", "").replaceAll("\\.$", "");
            }
            return formatted;
        }
    }
    
    // Keyboard support
    @Override
    public void keyPressed(KeyEvent e) {
        char keyChar = e.getKeyChar();
        int keyCode = e.getKeyCode();
        
        if (keyChar >= '0' && keyChar <= '9') {
            handleNumber(String.valueOf(keyChar));
        } else if (keyChar == '.') {
            handleDecimal();
        } else if (keyChar == '+') {
            handleOperator("+");
        } else if (keyChar == '-') {
            handleOperator("-");
        } else if (keyChar == '*') {
            handleOperator("×");
        } else if (keyChar == '/') {
            handleOperator("÷");
        } else if (keyCode == KeyEvent.VK_ENTER || keyChar == '=') {
            handleEquals();
        } else if (keyCode == KeyEvent.VK_ESCAPE) {
            handleClear();
        } else if (keyCode == KeyEvent.VK_BACK_SPACE) {
            handleBackspace();
        } else if (keyCode == KeyEvent.VK_S) {
            handleScientificFunction("sin");
        } else if (keyCode == KeyEvent.VK_C) {
            handleScientificFunction("cos");
        } else if (keyCode == KeyEvent.VK_T) {
            handleScientificFunction("tan");
        } else if (keyCode == KeyEvent.VK_L) {
            handleScientificFunction("ln");
        } else if (keyCode == KeyEvent.VK_G) {
            handleScientificFunction("log");
        } else if (keyCode == KeyEvent.VK_R) {
            handleScientificFunction("√");
        } else if (keyCode == KeyEvent.VK_P) {
            handleScientificFunction("π");
        } else if (keyCode == KeyEvent.VK_E) {
            handleScientificFunction("e");
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdvancedCalculator());
    }
}
