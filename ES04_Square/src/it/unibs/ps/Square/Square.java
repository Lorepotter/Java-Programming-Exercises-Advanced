package it.unibs.ps.Square;
import java.awt.Rectangle;

public class Square extends Rectangle {
	private static final String msgSquare = "Il quadrato di lato %d è centrato nel punto di coordinate: (%d, %d).";
	private static final long serialVersionUID = 2l;
	public Square(int x, int y, int lato) {
		super();
		this.setLocation(x - (lato / 2), y - (lato / 2));
		this.setSize(lato);
	}
	
	public void setSize(int dim) {
		super.setSize(dim, dim);
	}
	
	public int getArea() {
		int widght = (int) this.getWidth();
		int height = (int) this.getHeight();
		int a = widght * height;
		return a;
	}
	
	public void setSize(int widght, int height) {
		if(widght != height) {
			throw new IllegalArgumentException();
		} 
		this.setSize(widght);
	}
	public String toString() {
		int x = (int) this.getX();
		int y = (int) this.getY();
		int lato = (int) this.getWidth();
		return String.format(msgSquare, lato,x, y);
	}
	public boolean equals(Object other) {
		Square square = (Square) other;
		if(this.width == square.getWidth() && this.x == square.getX() && this.y == square.getY()) {
			return true;
		}
		return false;
	}
}
