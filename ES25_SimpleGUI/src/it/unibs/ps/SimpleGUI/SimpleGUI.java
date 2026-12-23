package it.unibs.ps.SimpleGUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleGUI extends JFrame {
	  private static final long serialVersionUID = 1L;

    public SimpleGUI() {

        super("SimpleGUI");

        setBounds(100, 100, 400, 150);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panelA = new JPanel();
        JPanel panelB = new JPanel();

        panelA.setLayout(new FlowLayout());
        panelB.setLayout(new FlowLayout());

        JLabel label = new JLabel();
        JTextField txt = new JTextField("Inserisci il testo qui!", 20);
        JButton button = new JButton("Premimi!");

        panelA.add(txt);

        panelB.add(button);
        panelB.add(label);

        ActionListener buttonPressed = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(txt.getText());
            }

        };

        button.addActionListener(buttonPressed);

        add(panelA, BorderLayout.NORTH);
        add(panelB, BorderLayout.CENTER);

        setVisible(true);
    }
}
