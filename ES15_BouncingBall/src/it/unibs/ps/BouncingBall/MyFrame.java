package it.unibs.ps.BouncingBall;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFrame extends JFrame {
	private static final long serialVersionUID = 3L;
	private JBallPanel jBallPanel = new JBallPanel();
    private Timer timer;

    public MyFrame() {
        super("Bouncing Ball");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(jBallPanel, BorderLayout.CENTER);
        JPanel panelMain = new JPanel();
        panelMain.setBackground(Color.BLACK);  // Sfondo del pannello dei pulsanti in nero
        JButton start = new JButton("Start");
        JButton exit = new JButton("Close");
        start.setForeground(Color.WHITE);
        start.setBackground(Color.BLACK);
        exit.setForeground(Color.WHITE);
        exit.setBackground(Color.BLACK);
        panelMain.add(start);
        panelMain.add(exit);
        add(panelMain, BorderLayout.SOUTH);
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        start.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startAnimation();
            }
        });
    }

    private void startAnimation() {
        if (timer == null || !timer.isRunning()) {
            timer = new Timer(12, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jBallPanel.updateBallPosition();
                }
            });
            timer.start();
        }
    }
}