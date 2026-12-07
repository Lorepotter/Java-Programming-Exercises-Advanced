package it.unibs.ps.CalculatorNewVersion;
import java.awt.*;
import java.math.BigDecimal;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyFrame extends JFrame {
    private static final long serialVersionUID = 4L;
    private String currentExpression = "";
    private final JTextArea historyArea;
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    public MyFrame() {
        super("CalculaTor!");
        setBounds(100, 100, 900, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBackground(Color.BLACK);
        setLayout(new BorderLayout());
        JPanel pResult = new JPanel(new GridLayout(2, 1));
        pResult.setBackground(Color.BLACK);
        JLabel resultLabel = new JLabel("0");
        resultLabel.setForeground(Color.WHITE);
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 40));
        JLabel errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        pResult.add(resultLabel);
        pResult.add(errorLabel);
        JPanel pButtons = new JPanel(new GridLayout(6, 4, 5, 5));
        pButtons.setBackground(Color.BLACK);
        String[] buttonLabels = {
            "(", ")", "^", "<-", 
            "7", "8", "9", "/", 
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ",", "=", "+",
            "C", "%", "H", "Exit"
        };
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Arial", Font.PLAIN, 18));
        historyArea.setBackground(Color.BLACK);  
        historyArea.setForeground(Color.WHITE);  
        JScrollPane scrollPane = new JScrollPane(historyArea);
        ActionListener inputListener = e -> updateInput(resultLabel, errorLabel, e.getActionCommand());
        ActionListener equalListener = e -> executor.submit(() -> calculateAndShowResult(resultLabel, errorLabel));
        ActionListener deleteListener = e -> deleteOneDigit(resultLabel);
        ActionListener clearListener = e -> resetCalculator(resultLabel, errorLabel);
        ActionListener historyListener = e -> showHistory();
        addButtonsToPanel(pButtons, buttonLabels, inputListener, equalListener, deleteListener, clearListener, historyListener);
        add(pResult, BorderLayout.NORTH);
        add(pButtons, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.EAST);
    }

    private void addButtonsToPanel(JPanel panel, String[] labels, ActionListener inputListener,
                                   ActionListener equalListener, ActionListener deleteListener,
                                   ActionListener clearListener, ActionListener historyListener) {
        Font buttonFont = new Font("Arial", Font.BOLD, 30);
        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(buttonFont);
            button.setBackground(Color.BLACK);
            button.setForeground(Color.WHITE);
            switch (label) {
                case "=" -> button.addActionListener(equalListener);
                case "<-" -> button.addActionListener(deleteListener);
                case "C" -> button.addActionListener(clearListener);
                case "H" -> button.addActionListener(historyListener);
                case "Exit" -> button.addActionListener(e -> System.exit(0));
                default -> button.addActionListener(inputListener);
            }
            panel.add(button);
        }
    }

    private void updateInput(JLabel resultLabel, JLabel errorLabel, String input) {
        errorLabel.setText(""); // Clear previous error
        if ("0".equals(resultLabel.getText()) && !input.matches("[+\\-*/^%)]")) {
            currentExpression = "";
        }
        
        currentExpression += input;
        resultLabel.setText(currentExpression);
    }

    private void calculateAndShowResult(JLabel resultLabel, JLabel errorLabel) {
        try {
            BigDecimal result = evaluateExpression(currentExpression);
            String resultText = result.stripTrailingZeros().toPlainString();
            String displayExpression = currentExpression + " = " + resultText;
            resultLabel.setText(displayExpression); 
            appendToHistory(displayExpression); 
            currentExpression = resultText; 
        } catch (Exception e) {
            errorLabel.setText("Errore: " + e.getMessage());
        }
    }

    private BigDecimal evaluateExpression(String expression) {
        try {
            net.objecthunter.exp4j.operator.Operator powerOperator = new net.objecthunter.exp4j.operator.Operator("^", 2, true, net.objecthunter.exp4j.operator.Operator.PRECEDENCE_POWER) {
                    @Override
                    public double apply(double... args) {
                        return Math.pow(args[0], args[1]);
                    }
                };
            Expression exp = new ExpressionBuilder(expression).operator(powerOperator).build();
            return BigDecimal.valueOf(exp.evaluate());
        } catch (ArithmeticException ae) {
            throw new IllegalArgumentException("Errore aritmetico");
        } catch (Exception e) {
            throw new IllegalArgumentException("Espressione non valida");
        }
    }


    private void deleteOneDigit(JLabel resultLabel) {
        if (!currentExpression.isEmpty()) {
            currentExpression = currentExpression.substring(0, currentExpression.length() - 1);
            resultLabel.setText(currentExpression.isEmpty() ? "0" : currentExpression);
        }
    }

    private void resetCalculator(JLabel resultLabel, JLabel errorLabel) {
        currentExpression = "";
        resultLabel.setText("0");
        errorLabel.setText("");
    }

    private void appendToHistory(String operation) {
        SwingUtilities.invokeLater(() -> historyArea.append(operation + "\n"));
    }

    private void showHistory() {
        JTextArea customHistoryArea = new JTextArea(historyArea.getText());
        customHistoryArea.setEditable(false);
        customHistoryArea.setFont(new Font("Arial", Font.PLAIN, 18));
        customHistoryArea.setBackground(Color.BLACK); 
        customHistoryArea.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(customHistoryArea);
        scrollPane.getViewport().setBackground(Color.BLACK); 
        UIManager.put("OptionPane.background", Color.BLACK); 
        UIManager.put("Panel.background", Color.BLACK); 
        JOptionPane.showMessageDialog(this, scrollPane, "Storico Calcoli", JOptionPane.INFORMATION_MESSAGE);
    }
}
