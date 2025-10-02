package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Simple test calculator to debug display logic
 */
public class TestCalculator extends JFrame implements ActionListener {
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private String fullExpression = "";
    
    public TestCalculator() {
        setTitle("Test Calculator - Display Debug");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        // Create display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(30, 30, 30));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create simple buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        buttonPanel.setBackground(new Color(45, 45, 45));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] buttons = {"1", "2", "3", "+", "4", "5", "6", "="};
        
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(60, 60, 60));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setPreferredSize(new Dimension(80, 60));
            button.addActionListener(this);
            buttonPanel.add(button);
        }
        
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        System.out.println("Button pressed: " + command);
        System.out.println("Before - currentInput: '" + currentInput + "', operator: '" + operator + "', fullExpression: '" + fullExpression + "'");
        
        if (command.matches("[0-9]")) {
            handleNumber(command);
        } else if (command.equals("+")) {
            handleOperator(command);
        } else if (command.equals("=")) {
            handleEquals();
        }
        
        System.out.println("After - currentInput: '" + currentInput + "', operator: '" + operator + "', fullExpression: '" + fullExpression + "'");
        System.out.println("Display shows: '" + display.getText() + "'");
        System.out.println("---");
    }
    
    private void handleNumber(String number) {
        if (currentInput.isEmpty() || fullExpression.contains("=")) {
            currentInput = number;
            fullExpression = "";
        } else {
            currentInput += number;
        }
        updateDisplay();
    }
    
    private void handleOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            fullExpression = firstNumber + " " + op + " ";
            currentInput = "";
        }
        updateDisplay();
    }
    
    private void handleEquals() {
        if (!currentInput.isEmpty() && !operator.isEmpty()) {
            double secondNumber = Double.parseDouble(currentInput);
            double result = firstNumber + secondNumber; // Simple addition for test
            
            String completeOperation = fullExpression + secondNumber + " = " + result;
            display.setText(completeOperation);
            
            currentInput = String.valueOf(result);
            fullExpression = "";
            operator = "";
        }
    }
    
    private void updateDisplay() {
        System.out.println("updateDisplay called");
        if (!fullExpression.isEmpty() && !currentInput.isEmpty()) {
            display.setText(fullExpression + currentInput);
            System.out.println("Case 1: fullExpression + currentInput = '" + fullExpression + currentInput + "'");
        } else if (!currentInput.isEmpty()) {
            display.setText(currentInput);
            System.out.println("Case 2: currentInput = '" + currentInput + "'");
        } else if (!fullExpression.isEmpty()) {
            display.setText(fullExpression);
            System.out.println("Case 3: fullExpression = '" + fullExpression + "'");
        } else {
            display.setText("0");
            System.out.println("Case 4: default = '0'");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestCalculator());
    }
}
