package it.unibs.ps.BouncingBall;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class Ball {
	private static final double  xSize = 15;
	private static final double  ySize = 15;
	private double x = 0, y = 0;
	private int speedX = 2;
	private int speedY = 2;
	
	public Ellipse2D getShape() {
		return new Ellipse2D.Double(x, y, xSize, ySize);
	}
	
	public void move(Rectangle2D bounds) {
		x += speedX;
		y += speedY;
		if(x < bounds.getMinX()) {
			x = bounds.getMinX();
			speedX = -speedX;
		} if(x > bounds.getMaxX()) {
			x = bounds.getMaxX() - xSize;
			speedX = -speedX;
		} if(y < bounds.getMinY()) {
			y =  bounds.getMinY();
			speedY = -speedY;
		} if(y > bounds.getMaxY()) {
			y = bounds.getMaxY() - ySize;
			speedY = -speedY;
		}
	}
}
