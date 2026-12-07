package it.unibs.ps.Fruits;

public class Apple extends Fruit {
	private static final String msgApple = "Questa è una mela  di peso: %.2fg.";

	public Apple(double weight) {
		super(weight);
	}
	
	public String toString() {
		return String.format(msgApple, this.getWeight());
	}
}
