package it.unibs.ps.Fruits;

public class Peach extends Fruit {
	private static final String msgPeach = "Questa è una pesca di peso: %.2fg.";

	public Peach(double weight) {
		super(weight);
	}
	
	public String toString() {
		return String.format(msgPeach, this.getWeight());
	}
}
