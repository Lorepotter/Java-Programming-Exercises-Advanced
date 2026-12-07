package it.unibs.ps.CalculatorOldVersion;
import java.awt.*;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class MyFrame extends JFrame {
	private static final long serialVersionUID = 4L;
	private String first, second;
	String operator;
	boolean firstNumberFinished = false;
	public MyFrame() {
        super("CalculaTor!");
        setBounds(100, 100, 800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBackground(Color.BLACK);
        setLayout(new BorderLayout());
        JPanel pResult = new JPanel(new GridLayout(2, 1)); 
        pResult.setBackground(Color.BLACK); 
        JLabel resultLabel = new JLabel("0");
        resultLabel.setForeground(Color.WHITE); 
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        resultLabel.setFont(new Font("Arial", Font.BOLD, 50)); 
        JLabel errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 30)); // Font per messaggi
        pResult.add(resultLabel);
        pResult.add(errorLabel);
        JPanel pButtons = new JPanel();
        pButtons.setLayout(new GridLayout(5, 4, 5, 5)); 
        pButtons.setBackground(Color.BLACK); 
        String[] buttonLabels = {
        	"/", "%", "^", "<-", 
            "7", "8", "9", "*", 
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ",", "=", "C",
        };
        ActionListener inputListener = new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		savingDatassettingLabelWithButtons(resultLabel, errorLabel, e);
        	}
        };
        ActionListener equalListener = new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                calculatingResultAndPrintOnLabel(resultLabel, errorLabel);
        	}
        };
        ActionListener deleteListener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteOneDigit(resultLabel, errorLabel);
            }
        };
        ActionListener cancelllListener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("0");
                errorLabel.setText("");
                resetValues();
            }
        };
        addButtonsPanel(pButtons, buttonLabels, inputListener, equalListener, deleteListener, cancelllListener);
        add(pResult, BorderLayout.NORTH); 
        add(pButtons, BorderLayout.CENTER); 
	}

	private void addButtonsPanel(JPanel pButtons, String[] buttonLabels, ActionListener inputListener,
			ActionListener equalListener, ActionListener deleteListener, ActionListener cancelllListener) {
		Font buttonFont = new Font("Arial", Font.BOLD, 40); 
        for (String labelText : buttonLabels) {
            JButton button = new JButton(labelText);
            button.setSize(50, 50);
            button.setBackground(Color.BLACK);
            button.setForeground(Color.WHITE);
            button.setFont(buttonFont);
            if (isNumeric(labelText) || isOperator(labelText) || labelText.equals(",")) {
                button.addActionListener(inputListener);
            } else if (labelText.equals("=")) {
                button.addActionListener(equalListener);
            } else if (labelText.equals("<-")) {
                button.addActionListener(deleteListener);
            } else if (labelText.equals("C")) {
            	button.addActionListener(cancelllListener);
            }
            pButtons.add(button);
        }
	}
	
	private boolean isNumeric(String str) {
	    try {
	        Integer.parseInt(str); 
	        return true;
	    } catch (NumberFormatException e) {
	        return false;
	    }
	}
	
	private boolean isOperator(String str) {
	    return "+-*/%^".contains(str);
	}

	private void savingDatassettingLabelWithButtons(JLabel resultLabel, JLabel errorLabel, ActionEvent e) {
	    String buttonValue = e.getActionCommand();
	    String currentInput = resultLabel.getText();
	    if (isNumeric(buttonValue)) {
	        if (currentInput.equals("0")) {
	            currentInput = buttonValue;
	        } else {
	            currentInput += buttonValue;
	        }
	        if (firstNumberFinished) {
	            if (second == null) {
	                second = buttonValue;
	            } else {
	                second += buttonValue;
	            }
	        } else {
	            if (first == null) {
	                first = buttonValue;
	            } else {
	                first += buttonValue;
	            }
	        }
	    } else if (isOperator(buttonValue)) {
	        if (!firstNumberFinished && first != null) {
	            firstNumberFinished = true;
	            operator = buttonValue;
	            currentInput += buttonValue;
	        } else {
	            errorLabel.setText("Attenzione: è possibile eseguire una sola operazione alla volta!");
	            return;
	        }
	    } else if (buttonValue.equals(",")) {
	        if (firstNumberFinished) {
	            if (second == null || !second.contains(",")) {
	                currentInput += ",";
	                if (second == null) {
	                    second = "0.";
	                } else {
	                    second += ".";
	                }
	            }
	        } else {
	            if (first == null || !first.contains(",")) {
	                currentInput += ",";
	                if (first == null) {
	                    first = "0.";
	                } else {
	                    first += ".";
	                }
	            }
	        }
	    }
	    resultLabel.setText(currentInput);
	}

	private void calculatingResultAndPrintOnLabel(JLabel resultLabel, JLabel errorLabel) {
		String currentInput = resultLabel.getText();
		try {
            boolean isInteger = first.matches("\\d+") && second.matches("\\d+");
            if (isInteger) {
                BigInteger num1 = new BigInteger(first);
                BigInteger num2 = new BigInteger(second);
                BigInteger result = calculateResult(operator, num1, num2);
                resultLabel.setText(currentInput + "=" + result.toString());
            } else {
                BigDecimal num1 = new BigDecimal(first.replace(",", "."));
                BigDecimal num2 = new BigDecimal(second.replace(",", "."));
                BigDecimal result = calculateResult(operator, num1, num2);
                String resultValue = result.stripTrailingZeros().toPlainString().replace(".", ",");
                resultLabel.setText(currentInput + "=" + resultValue);
            }
        } catch (Exception ex) {
            errorLabel.setText("Errore: " + ex.getMessage());
        }
	}
	
	private BigInteger calculateResult(String operator, BigInteger num1, BigInteger num2) {
	    switch (operator) {
	        case "+":
	            return num1.add(num2);
	        case "-":
	            return num1.subtract(num2);
	        case "*":
	            return num1.multiply(num2);
	        case "/": {
		            if (num2.equals(BigInteger.ZERO)) {
		                throw new ArithmeticException("Divisione per zero!");
		            }
		            return num1.divide(num2);
	        }
	        case "%":
	            return num1.mod(num2);
	        case "^":
	            return num1.pow(num2.intValue());
	        default:
	            throw new IllegalArgumentException("Operatore non valido!");
	    }
	}

	private BigDecimal calculateResult(String operator, BigDecimal num1, BigDecimal num2) {
	    switch (operator) {
	        case "+":
	            return num1.add(num2);
	        case "-":
	            return num1.subtract(num2);
	        case "*":
	            return num1.multiply(num2);
	        case "/": {
		            if (num2.equals(BigDecimal.ZERO)) {
		                throw new ArithmeticException("Divisione per zero!");
		            }
		            return num1.divide(num2, new MathContext(20, RoundingMode.HALF_UP)); 
	    	}
	        case "%":
	            return num1.remainder(num2);
	        case "^":
	            return num1.pow(num2.intValue());
	        default:
	            throw new IllegalArgumentException("Operatore non valido!");
	    }
	}

	private void deleteOneDigit(JLabel resultLabel, JLabel errorLabel) {
		if(errorLabel.getText().equals("") == false) {
			errorLabel.setText("");
		}
		String currentInput = resultLabel.getText();
        if (currentInput.length() > 1) {
            String updatedInput = currentInput.substring(0, currentInput.length() - 1);
            resultLabel.setText(updatedInput);
            updateValues(updatedInput);
        } else {
            resultLabel.setText("0");
            resetValues(); 
        }
	}
	
	private void resetValues() {
	    first = "";
	    second = "";
	    operator = "";
	    firstNumberFinished = false;
	}
	
	private void updateValues(String updatedInput) {
	    if (operator == null || operator.isEmpty()) {
	        first = updatedInput.replace(",", ".");
	    } else {
	        String[] parts = updatedInput.split("\\Q" + operator + "\\E");
	        if (parts.length > 0) {
	            first = parts[0].replace(",", ".");
	        }
	        if (parts.length > 1) {
	            second = parts[1].replace(",", ".");
	        } else {
	            second = "";
	        }
	    }
	}
}

