package it.unibs.ps.Window;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class MyFrame{
	private JFrame frame;
	private JButton pressButton;
	private JButton aButton;
	private JButton bButton;
    private JTextField txt;
    private JPanel panel;
    private JLabel label;

	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);
        txt = new JTextField("Inserisci qualcosa.");
        txt.setBounds(50, 30, 400, 30);
        txt.setBackground(Color.BLACK);
        txt.setForeground(Color.WHITE);
        frame.getContentPane().add(txt);
        panel = new JPanel();
        panel.setBounds(50, 70, 400, 300);
        panel.setBackground(Color.BLACK);
        frame.getContentPane().add(panel);
        label = new JLabel();
        label.setForeground(Color.WHITE);
        panel.add(label);
        pressButton = new JButton("Premimi!");
        pressButton.setBounds(50, 120, 100, 30);
        pressButton.setBackground(Color.BLACK);
        pressButton.setForeground(Color.WHITE);
        frame.getContentPane().add(pressButton);
        aButton = new JButton("A");
        aButton.setBounds(200, 120, 100, 30);
        aButton.setBackground(Color.BLACK);
        aButton.setForeground(Color.WHITE);
        frame.getContentPane().add(aButton);
        bButton = new JButton("B");
        bButton.setBounds(350, 120, 100, 30);
        bButton.setBackground(Color.BLACK);
        bButton.setForeground(Color.WHITE);
        frame.getContentPane().add(bButton);
        pressButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(txt.getText());
            }
        });
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(e.getActionCommand());
            }
        };
        aButton.addActionListener(listener);
        bButton.addActionListener(listener);
        frame.setVisible(true);

	}
	
	public MyFrame() {
		initialize();
	}
}
