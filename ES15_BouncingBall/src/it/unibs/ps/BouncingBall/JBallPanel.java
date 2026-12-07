package it.unibs.ps.BouncingBall;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class JBallPanel extends JPanel {
	private static final long serialVersionUID = 5L;
    private Ball ball = new Ball();

    public JBallPanel() {
        setBackground(Color.BLACK);  // Imposta lo sfondo del pannello a nero
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);
        g2.fill(ball.getShape());
    }

    public void updateBallPosition() {
        ball.move(getBounds());
        repaint();
    }
}
