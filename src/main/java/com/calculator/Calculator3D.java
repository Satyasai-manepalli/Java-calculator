package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * 3D Calculator with enhanced visual effects
 * Features shadows, gradients, and depth for a 3D appearance
 */
public class Calculator3D extends JFrame implements ActionListener, KeyListener {
    private final Calculator calculator;
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private String fullExpression = "";
    private boolean isScientificMode = false;
    
    // 3D Color scheme
    private static final Color BACKGROUND_3D = new Color(35, 35, 35);
    private static final Color DISPLAY_3D = new Color(20, 20, 20);
    private static final Color BUTTON_3D_TOP = new Color(80, 80, 80);
    private static final Color BUTTON_3D_BOTTOM = new Color(40, 40, 40);
    private static final Color BUTTON_OPERATOR_TOP = new Color(255, 180, 0);
    private static final Color BUTTON_OPERATOR_BOTTOM = new Color(200, 120, 0);
    private static final Color TEXT_3D = Color.WHITE;
    
    public Calculator3D() {
        this.calculator = new Calculator();
        initialize3DGUI();
    }
    
    private void initialize3DGUI() {
        setTitle("3D Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        // Create 3D display
        create3DDisplay();
        
        // Create 3D content panel
        create3DContentPanel();
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void create3DDisplay() {
        display = new JTextField("0");
        
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(DISPLAY_3D);
        display.setForeground(TEXT_3D);
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        display.addKeyListener(this);
        display.setFocusable(true);
    }
    
    private void create3DContentPanel() {
        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 3D background gradient
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(50, 50, 50),
                    0, getHeight(), new Color(30, 30, 30)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                g2d.dispose();
            }
        };
        
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        JPanel basicPanel = create3DBasicPanel();
        JPanel scientificPanel = create3DScientificPanel();
        JButton toggleMode = create3DToggleButton();
        
        contentPanel.add(basicPanel);
        contentPanel.add(scientificPanel);
        
        add(display, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        add(toggleMode, BorderLayout.SOUTH);
    }
    
    private JPanel create3DBasicPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 8));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] buttons = {
            "C", "CE", "⌫", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };
        
        for (String text : buttons) {
            panel.add(create3DButton(text));
        }
        
        return panel;
    }
    
    private JPanel create3DScientificPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 6, 8, 8));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setVisible(false);
        
        String[] scientificButtons = {
            "sin", "cos", "tan", "ln", "log", "√",
            "x²", "x^y", "1/x", "!", "π", "e"
        };
        
        for (String text : scientificButtons) {
            panel.add(create3DButton(text));
        }
        
        return panel;
    }
    
    private JButton create3DButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Determine button colors
                Color topColor, bottomColor;
                if (text.matches("[0-9.]")) {
                    topColor = BUTTON_3D_TOP;
                    bottomColor = BUTTON_3D_BOTTOM;
                } else if (text.matches("[+\\-×÷=]")) {
                    topColor = BUTTON_OPERATOR_TOP;
                    bottomColor = BUTTON_OPERATOR_BOTTOM;
                } else if (text.matches("[C|CE|⌫]")) {
                    topColor = new Color(220, 60, 60);
                    bottomColor = new Color(180, 20, 20);
                } else {
                    topColor = new Color(120, 120, 120);
                    bottomColor = new Color(80, 80, 80);
                }
                
                // 3D gradient effect
                GradientPaint gradient = new GradientPaint(
                    0, 0, topColor,
                    0, getHeight(), bottomColor
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                
                // 3D border
                g2d.setColor(new Color(150, 150, 150));
                g2d.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8);
                
                // Highlight for 3D effect
                g2d.setColor(new Color(255, 255, 255, 50));
                g2d.drawLine(1, 1, getWidth()-2, 1);
                g2d.drawLine(1, 1, 1, getHeight()-2);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(TEXT_3D);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(80, 60));
        button.setOpaque(false);
        button.addActionListener(this);
        
        return button;
    }
    
    private JButton create3DToggleButton() {
        JButton button = new JButton("Scientific Mode") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 3D toggle button effect
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(0, 0, 0),
                    0, getHeight(), new Color(30, 30, 30)
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                // 3D border
                g2d.setColor(new Color(100, 100, 100));
                g2d.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setForeground(TEXT_3D);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(180, 45));
        button.setOpaque(false);
        button.addActionListener(e -> toggleScientificMode());
        
        return button;
    }
    
    private void toggleScientificMode() {
        isScientificMode = !isScientificMode;
        
        // Find and toggle the scientific panel
        Component[] components = ((JPanel) getContentPane().getComponent(1)).getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                // Check if this is the scientific panel by looking for scientific buttons
                if (panel.getComponentCount() > 0 && panel.getComponent(0) instanceof JButton) {
                    JButton firstButton = (JButton) panel.getComponent(0);
                    if (firstButton.getText().equals("sin")) {
                        panel.setVisible(isScientificMode);
                        break;
                    }
                }
            }
        }
        
        // Update button text
        JButton toggleButton = (JButton) getContentPane().getComponent(2);
        if (isScientificMode) {
            toggleButton.setText("Hide Scientific");
        } else {
            toggleButton.setText("Scientific Mode");
        }
        
        pack();
    }
    
    // All the calculator logic methods remain the same as AdvancedCalculator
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
    
    // Include all the calculator logic methods from AdvancedCalculator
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
            case "sin": result = calculator.sin(calculator.degreesToRadians(number)); break;
            case "cos": result = calculator.cos(calculator.degreesToRadians(number)); break;
            case "tan": result = calculator.tan(calculator.degreesToRadians(number)); break;
            case "ln": result = calculator.ln(number); break;
            case "log": result = calculator.log10(number); break;
            case "√": result = calculator.squareRoot(number); break;
            case "x²": result = calculator.power(number, 2); break;
            case "1/x": result = calculator.divide(1, number); break;
            case "!": result = calculator.factorial((int) number); break;
            case "π": result = Math.PI; break;
            case "e": result = Math.E; break;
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
            currentInput = formatResult(-number);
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
            display.setText(fullExpression + currentInput);
        } else if (!currentInput.isEmpty()) {
            display.setText(currentInput);
        } else if (!fullExpression.isEmpty()) {
            display.setText(fullExpression);
        } else {
            display.setText("0");
        }
    }
    
    private String formatResult(double result) {
        if (Double.isNaN(result) || Double.isInfinite(result)) {
            return "Error";
        }
        
        if (Math.abs(result - Math.round(result)) < 1e-10) {
            return String.valueOf((long) Math.round(result));
        } else {
            String formatted = String.valueOf(result);
            if (formatted.contains(".")) {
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
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator3D());
    }
}
