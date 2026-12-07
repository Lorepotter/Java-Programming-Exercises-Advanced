package it.unibs.ps.CalculatorNewVersion;

import javax.swing.SwingUtilities;

public class CalculatorTester {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MyFrame().setVisible(true));

	}

}
